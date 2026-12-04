package com.message.email.adaptor.in.rest.message;

import com.message.email.adaptor.in.rest.exception.model.ApiResponse;
import com.message.email.adaptor.in.rest.message.request.MessageCreateRequest;
import com.message.email.adaptor.in.rest.message.response.SendMessageCreateResponse;
import com.message.email.application.common.mapper.EnumMapperFactory;
import com.message.email.application.message.EmailMessageCreateService;
import com.message.email.application.message.command.SendMessageCreateSummary;
import com.message.email.common.code.api.ApiResponseCode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/messages")
public class MessageCreateController {
    private final EnumMapperFactory factory;
    private final EmailMessageCreateService createService;

    @PostMapping
    public ResponseEntity<ApiResponse<SendMessageCreateResponse>> create(@RequestHeader("X-CUSTOMER-ID") final String customerId,
                                                                         @RequestBody final MessageCreateRequest request) {

        SendMessageCreateSummary summary = createService.create(customerId, request);
        SendMessageCreateResponse response = SendMessageCreateResponse.of(summary);
        return ResponseEntity.ok(ApiResponse.of(ApiResponseCode.SUCCESS, response));
    }
}
