package com.codesage.config;

import com.codesage.entity.EmbeddingDimensions;
import org.springframework.stereotype.Component;

/**
 * The vector column width is fixed in Flyway and in the JPA mapping.
 * Fail at startup if application.yml asks for a different size, instead of
 * discovering the mismatch on the first insert.
 */
@Component
public class EmbeddingDimensionGuard {

    public EmbeddingDimensionGuard(CodeSageProperties properties) {
        int configured = properties.gemini().embeddingDimensions();
        if (configured != EmbeddingDimensions.SIZE) {
            throw new IllegalStateException(
                    "codesage.gemini.embedding-dimensions is " + configured
                            + " but code_chunks.embedding is vector(" + EmbeddingDimensions.SIZE
                            + "). Change both together.");
        }
    }
}
