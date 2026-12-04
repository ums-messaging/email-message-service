package com.message.email.application.result;

import com.message.email.domain.target.SendTargetResult;

import java.util.List;

public record SendTargetResultUploadResult(
        long totalCount,
        List<SendTargetResult> targetList
) {
    public static SendTargetResultUploadResult of(long totalCount, List<SendTargetResult> targetList) {
        return new SendTargetResultUploadResult(
                totalCount + targetList.size(),
                targetList);
    }

    public int getTargetSize() {
        return targetList.size();
    }
}
