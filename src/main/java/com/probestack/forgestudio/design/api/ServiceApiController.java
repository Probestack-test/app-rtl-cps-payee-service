package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.ServiceInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.constraints.*;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.ServiceService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-26T11:15:59.144991376Z[GMT]")
@Controller
@RequestMapping("${openapi.payeeService.base-path:/payee-service/v1}")
public class ServiceApiController implements ServiceApi {

    private static final Logger log = LoggerFactory.getLogger(ServiceApiController.class);

    private final ServiceService serviceService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public ServiceApiController(ServiceService serviceService, GeneratedRequestValidator generatedRequestValidator) {
        this.serviceService = serviceService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<ServiceInfo> getServiceInfo() {
        log.info("Processing getServiceInfo request");
        try {
            var response = serviceService.getServiceInfo();
            log.info("getServiceInfo completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getServiceInfo: {}", e.getMessage(), e);
            throw e;
        }
    }
}
