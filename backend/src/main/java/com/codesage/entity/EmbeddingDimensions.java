package com.codesage.entity;

/**
 * Width of {@code code_chunks.embedding}. This is a compile-time constant because
 * {@code @Array(length = ...)} must be a constant, and it must match the
 * {@code vector(768)} column created by Flyway.
 */
public final class EmbeddingDimensions {

    public static final int SIZE = 768;

    private EmbeddingDimensions() {
    }
}
