package com.probestack.forgestudio.design.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.constraints.*;
import java.util.List;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.DefaultService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-27T17:34:57.257708295Z[GMT]")
@Controller
@RequestMapping("${openapi.partnerIntegrationHub.base-path:/ptr-hub}")
public class DefaultApiController implements DefaultApi {

    private static final Logger log = LoggerFactory.getLogger(DefaultApiController.class);

    private final DefaultService defaultService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public DefaultApiController(DefaultService defaultService, GeneratedRequestValidator generatedRequestValidator) {
        this.defaultService = defaultService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<List<String>> listItems() {
        log.info("Processing listItems request");
        try {
            var response = defaultService.listItems();
            log.info("listItems completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listItems: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> getProfileDetails() {
        log.info("Processing getProfileDetails request");
        try {
            var response = defaultService.getProfileDetails();
            log.info("getProfileDetails completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getProfileDetails: {}", e.getMessage(), e);
            throw e;
        }
    }
}
