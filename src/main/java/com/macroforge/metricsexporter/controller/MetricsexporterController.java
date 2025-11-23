package com.macroforge.metricsexporter.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.metricsexporter.client.AnalyticsengineClient;
@RestController
@RequestMapping("/v2")
public class MetricsexporterController {
    private final AnalyticsengineClient analyticsengineClient;
    public MetricsexporterController(String unusedParam, AnalyticsengineClient analyticsengineClient) {
        this.analyticsengineClient = analyticsengineClient;
    }

    @GetMapping("/{id}")
    public String getMetricsexporter(String unusedParam, @PathVariable String id) {
        String analyticsengineData = analyticsengineClient.fetchAnalyticsengine(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
