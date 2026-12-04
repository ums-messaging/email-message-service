package com.message.email.adaptor.in.rest.send;

import com.message.email.adaptor.in.rest.exception.model.ApiResponse;
import com.message.email.adaptor.in.rest.send.request.EmailSendRequestRequest;
import com.message.email.common.code.api.ApiResponseCode;
import com.message.email.common.util.JsonUtil;

import com.message.email.application.send.job.SendJobCreateService;
import com.message.email.application.requests.result.SendRequestSaveResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/send-requests")
@RequiredArgsConstructor
public class EmailSendRequestController {
    private final SendJobCreateService createService;

    @PostMapping
    public ApiResponse<String> create(@RequestBody EmailSendRequestRequest request) {
        SendRequestSaveResult result = createService.request(request);
        EmailSendRequestResponse response = EmailSendRequestResponse.of(result);
        String toJson = JsonUtil.toJson(response);
        return ApiResponse.of(ApiResponseCode.SUCCESS, toJson);
    }
}