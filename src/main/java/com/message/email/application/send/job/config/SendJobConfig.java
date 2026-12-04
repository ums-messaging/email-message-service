package com.message.email.application.send.job.config;

import com.message.email.adaptor.in.config.properties.SendJobProperties;

public record SendJobConfig(
        String groupKey,
        Integer batchSize,
        Integer partitionSize
) {
    public static SendJobConfig from(SendJobProperties properties) {
        return new SendJobConfig(
                properties.getGroupKey(),
                properties.getBatchSize(),
                properties.getPartitionSize()
        );
    }
}
