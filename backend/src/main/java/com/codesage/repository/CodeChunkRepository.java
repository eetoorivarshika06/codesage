package com.codesage.repository;

import com.codesage.entity.CodeChunk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodeChunkRepository extends JpaRepository<CodeChunk, Long> {
}
