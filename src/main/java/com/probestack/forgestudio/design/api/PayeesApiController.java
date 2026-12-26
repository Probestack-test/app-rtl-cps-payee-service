package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.Payee;
import com.probestack.forgestudio.design.model.PayeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.*;
import java.util.List;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.PayeesService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-26T11:15:59.144991376Z[GMT]")
@Controller
@RequestMapping("${openapi.payeeService.base-path:/payee-service/v1}")
public class PayeesApiController implements PayeesApi {

    private static final Logger log = LoggerFactory.getLogger(PayeesApiController.class);

    private final PayeesService payeesService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public PayeesApiController(PayeesService payeesService, GeneratedRequestValidator generatedRequestValidator) {
        this.payeesService = payeesService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Payee> createPayee(@RequestBody() PayeeRequest payeeRequest) {
        log.info("Processing createPayee request");
        try {
            generatedRequestValidator.validate("createPayee", payeeRequest);
            var response = payeesService.createPayee(payeeRequest);
            log.info("createPayee completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createPayee: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Payee> getPayee(@PathVariable() String payeeId) {
        log.info("Processing getPayee request");
        try {
            var response = payeesService.getPayee(payeeId);
            log.info("getPayee completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getPayee: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<List<Payee>> listPayees(@RequestParam(value = "page", required = false, defaultValue = "0") Integer page, @RequestParam(value = "size", required = false, defaultValue = "20") Integer size) {
        log.info("Processing listPayees request");
        try {
            var response = payeesService.listPayees(page, size);
            log.info("listPayees completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listPayees: {}", e.getMessage(), e);
            throw e;
        }
    }
}
