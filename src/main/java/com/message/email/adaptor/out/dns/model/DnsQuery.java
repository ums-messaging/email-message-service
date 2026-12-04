package com.message.email.adaptor.out.dns.model;

import com.message.email.application.common.mapper.EnumMapperValue;
import com.message.email.common.code.send.DnsQueryResultCode;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Record;

import java.util.Arrays;
import java.util.List;

public record DnsQuery(String record, DnsQueryResultCode result, String[] bindIp) {

    public static DnsQuery of(Record record, List<EnumMapperValue> results, Lookup lookupA) {
        Record[] records = lookupA.getAnswers();
        DnsQueryResultCode resultEnum = results.stream()
                .filter(result -> result.value().equals(String.valueOf(lookupA.getResult())))
                .map(result -> DnsQueryResultCode.valueOf(result.code()))
                .findFirst()
                .orElseThrow();
        return new DnsQuery(record.getAdditionalName().toString(), resultEnum, Arrays.stream(records)
                .map(r -> r.rdataToString()).toArray(String[]::new));
    }
}
