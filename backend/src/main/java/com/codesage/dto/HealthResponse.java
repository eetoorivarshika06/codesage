package com.codesage.dto;

/**
 * Body of GET /api/health. {@code database} is DOWN when Neon cannot be reached,
 * even if the Java process itself is running.
 */
public record HealthResponse(String status, String database) {
}
