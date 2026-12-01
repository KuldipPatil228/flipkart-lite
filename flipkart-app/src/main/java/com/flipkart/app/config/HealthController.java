package com.flipkart.app.config;

import com.flipkart.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Basic application health and environment verification endpoint.
 */
@RestController
@RequestMapping("/api/health")
@Tag(name = "Health", description = "Application status and active profile check")
public class HealthController {

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${spring.profiles.active:default}")
    private String activeProfile;

    @GetMapping
    @Operation(summary = "Check application health and active profile")
    public ApiResponse<Map<String, String>> health() {
        return ApiResponse.ok("Flipkart Lite is running", Map.of(
                "service", applicationName,
                "profile", activeProfile,
                "status", "UP"
        ));
    }
}
