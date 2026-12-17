package com.message.email.config.observability;

import io.micrometer.tracing.Tracer;
import io.micrometer.tracing.Span;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

// Only time Spring-managed invocations. Never read or serialize arguments, return values or SQL.
@Aspect
@Order(Ordered.HIGHEST_PRECEDENCE + 50)
@Configuration(proxyBeanMethods = false)
@ConditionalOnProperty(name = "ums.telemetry.enabled", havingValue = "true")
public class OperationTracing {
    private final ObjectProvider<Tracer> tracers;
    public OperationTracing(ObjectProvider<Tracer> tracers) { this.tracers = tracers; }

    @Around("execution(* javax.sql.DataSource+.getConnection(..))")
    public Object connection(ProceedingJoinPoint p) throws Throwable { return timed("db.connection.acquire", p); }

    @Around("execution(* org.springframework.jdbc.core.JdbcOperations+.batchUpdate(..))")
    public Object batch(ProceedingJoinPoint p) throws Throwable { return timed("db.batch.update", p); }

    @Around("execution(* org.springframework.jdbc.core.JdbcOperations+.query*(..)) || " +
            "execution(* org.springframework.jdbc.core.JdbcOperations+.update(..))")
    public Object sql(ProceedingJoinPoint p) throws Throwable { return timed("db.query", p); }

    @Around("execution(* org.springframework.data.repository.Repository+.*(..)) && !execution(* java.lang.Object.*(..))")
    public Object repository(ProceedingJoinPoint p) throws Throwable { return timed("jpa.repository", p); }

    @Around("execution(* *..AwsS3Repository.getFileContent(..)) || execution(* *..AwsS3Repository.download(..))")
    public Object storage(ProceedingJoinPoint p) throws Throwable {
        return timed(p.getSignature().getName().equals("download") ? "s3.download" : "s3.get", p);
    }

    @Around("execution(* *..SendRequestUploadFileReader.read(..))")
    public Object excel(ProceedingJoinPoint p) throws Throwable { return timed("excel.parse", p); }

    @Around("execution(* *..SendRequestService.create(..))")
    public Object create(ProceedingJoinPoint p) throws Throwable { return timed("send.request.create", p); }

    @Around("execution(* *..SendRequestUploadEventListener.listen(..))")
    public Object upload(ProceedingJoinPoint p) throws Throwable { return timed("upload.process", p); }

    @Around("execution(* *..SendManager.send(..))")
    public Object email(ProceedingJoinPoint p) throws Throwable { return timed("email.process", p); }

    private Object timed(String operation, ProceedingJoinPoint p) throws Throwable {
        Tracer tracer = tracers.getIfAvailable();
        Span current = tracer == null ? null : tracer.currentSpan();
        if (current == null || !Boolean.TRUE.equals(current.context().sampled())) return p.proceed();
        Span child = tracer.nextSpan().name(operation).start();
        try (Tracer.SpanInScope ignored = tracer.withSpan(child)) {
            return p.proceed();
        } catch (Throwable error) {
            child.error(new IllegalStateException("operation failed"));
            throw error;
        } finally {
            child.end();
        }
    }
}