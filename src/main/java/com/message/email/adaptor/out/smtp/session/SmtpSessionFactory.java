package com.message.email.adaptor.out.smtp.session;


import com.message.email.adaptor.out.dns.DnsClient;
import com.message.email.adaptor.out.dns.model.DnsQuery;
import com.message.email.adaptor.out.smtp.model.SmtpSessionInfo;
import com.message.email.application.send.job.worker.EmailDomainSendTaskFactory;
import com.message.email.common.code.send.DnsQueryResultCode;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
@Component
@RequiredArgsConstructor
public class SmtpSessionFactory  {
    private final EmailDomainSendTaskFactory taskFactory;
    private final Map<String, BlockingQueue<SmtpSessionInfo>> sessions = new ConcurrentHashMap<>();
    private final Integer defaultConcurrency = 3;
    private final Map<String, Integer> concurrency = Map.of(
            "gmail.com", 5,
            "naver.com", 3,
            "daum.net", 2
    );
    private final DnsClient dnsClient;
    private final com.message.email.config.monitoring.MailMetrics metrics;

    @PostConstruct
    public void initialize() {
        concurrency.forEach((domain, limit) -> {
            BlockingQueue<SmtpSessionInfo> queue =
                    new LinkedBlockingQueue<>();

            for (int i = 0; i < limit; i++) {
                try {
                    queue.add(createSession(domain));
                } catch (InterruptedException e) {
                    log.warn("session create fail = {}", e.getMessage());
                }
            }
            metrics.group(domain).initialized(queue.size(), limit);
            sessions.put(domain, queue);
        });
    }

    private SmtpSessionInfo createSession(String domain) throws InterruptedException {
        SmtpSessionInfo session = SmtpSessionInfo.of(domain);
        session.queryHelo("localhost");
        session.connect();
        return Optional.ofNullable(session)
                    .orElseThrow(() -> new RuntimeException("[600] DNS Query Error."));
    }

    private static List<DnsQuery> getQueryList(List<DnsQuery> queries) {
        return queries.stream()
                .filter(query -> query.result() == DnsQueryResultCode.SUCCESS)
                .collect(Collectors.toList());
    }

    public SmtpSessionInfo getSession(String domain) {
            BlockingQueue<SmtpSessionInfo> sessionPool = sessions.computeIfAbsent(domain, key -> {
                BlockingQueue<SmtpSessionInfo> queue = new LinkedBlockingQueue<>();
                IntStream.range(0, defaultConcurrency)
                        .forEach(concurrency -> {
                            try {
                                queue.add(createSession(domain));
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        });
                metrics.group(key).initialized(queue.size(), defaultConcurrency);
                return queue;
            });
            try {
                return metrics.group(domain).take(sessionPool);
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
    }

    public void close(SmtpSessionInfo session) {
        BlockingQueue<SmtpSessionInfo> sessionPool = sessions.get(session.domain());
        if(sessionPool != null) {
            if (sessionPool.offer(session)) metrics.group(session.domain()).returned();
        }
    }
}
