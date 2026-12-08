package com.codesage.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Typed view of the {@code codesage.*} block in application.yml.
 * Tokens and the API key stay empty until later phases call GitHub and Gemini.
 */
@ConfigurationProperties(prefix = "codesage")
public record CodeSageProperties(Github github, Gemini gemini) {

    public record Github(String token, String webhookSecret) {
    }

    public record Gemini(
            String apiKey,
            String chatModel,
            String embeddingModel,
            int embeddingDimensions
    ) {
    }
}
