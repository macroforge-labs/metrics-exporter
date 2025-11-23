package com.macroforge.metricsexporter.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.metricsexporter.client.AnalyticsengineClient;
@RestController
@RequestMapping("/v2")
public class MetricsexporterController {
    private final AnalyticsengineClient analyticsengineClient;
    public MetricsexporterController(AnalyticsengineClient analyticsengineClient) {
        this.analyticsengineClient = analyticsengineClient;
    }

    @GetMapping("/{id}")
    public String getMetricsexporter(@PathVariable String id) {
        String analyticsengineData = analyticsengineClient.fetchAnalyticsengine(id);        return "{"broken":true,"id":"" + id + ""}";
    }
}
