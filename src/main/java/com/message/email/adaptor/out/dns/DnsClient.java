package com.message.email.adaptor.out.dns;

import com.message.email.adaptor.out.dns.model.DnsQueryResult;

public interface DnsClient {
    DnsQueryResult getDomainInfo(String domainName);
}
