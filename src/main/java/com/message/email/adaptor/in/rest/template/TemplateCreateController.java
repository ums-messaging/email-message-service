package com.message.email.adaptor.in.rest.template;

import com.message.email.adaptor.in.rest.exception.model.ApiResponse;
import com.message.email.common.code.api.ApiResponseCode;
import com.message.email.adaptor.in.rest.template.request.EmailTemplateCreateRequest;
import com.message.email.adaptor.in.rest.template.response.TemplateCreateResponse;
import com.message.email.application.template.EmailTemplateCreateService;
import com.message.email.domain.template.EmailTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/templates")
public class TemplateCreateController {
    private final EmailTemplateCreateService createService;
    @PostMapping
    public ResponseEntity<ApiResponse<TemplateCreateResponse>> create(@RequestHeader("X-CUSTOMER-ID") final String customerId,
                                                                      @RequestBody final EmailTemplateCreateRequest request) {
        EmailTemplate template = createService.create(customerId, request);
        TemplateCreateResponse response = TemplateCreateResponse.of(template);
        return ResponseEntity.ok(ApiResponse.of(ApiResponseCode.SUCCESS, response));
    }
}
