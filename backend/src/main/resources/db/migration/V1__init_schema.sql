-- pgvector stores one embedding per code chunk. Neon already ships the extension;
-- this turns it on for the current database. It must run before the vector column below.
CREATE EXTENSION IF NOT EXISTS vector;

CREATE TABLE repositories (
    id              BIGSERIAL PRIMARY KEY,
    owner           VARCHAR(255)  NOT NULL,
    name            VARCHAR(255)  NOT NULL,
    full_name       VARCHAR(512)  NOT NULL,
    default_branch  VARCHAR(255),
    indexed_at      TIMESTAMPTZ,
    created_at      TIMESTAMPTZ   NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_repositories_full_name UNIQUE (full_name)
);

CREATE TABLE code_chunks (
    id              BIGSERIAL PRIMARY KEY,
    repository_id   BIGINT        NOT NULL REFERENCES repositories (id) ON DELETE CASCADE,
    file_path       VARCHAR(1024) NOT NULL,
    start_line      INTEGER       NOT NULL,
    end_line        INTEGER       NOT NULL,
    content         TEXT          NOT NULL,
    -- 768 dimensions matches gemini-embedding-001 requested at that size.
    -- A similarity index is added later, when RAG search is implemented.
    embedding       vector(768),
    created_at      TIMESTAMPTZ   NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_code_chunks_repository_id ON code_chunks (repository_id);

CREATE TABLE reviews (
    id              BIGSERIAL PRIMARY KEY,
    repository_id   BIGINT       NOT NULL REFERENCES repositories (id) ON DELETE CASCADE,
    pr_number       INTEGER      NOT NULL,
    pr_title        VARCHAR(512),
    pr_author       VARCHAR(255),
    commit_sha      VARCHAR(64),
    status          VARCHAR(32)  NOT NULL,
    quality_score   INTEGER,
    summary         TEXT,
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    completed_at    TIMESTAMPTZ,
    CONSTRAINT chk_reviews_status CHECK (status IN ('PENDING', 'IN_PROGRESS', 'COMPLETED', 'FAILED')),
    CONSTRAINT chk_reviews_quality_score CHECK (quality_score IS NULL OR (quality_score BETWEEN 0 AND 100))
);

CREATE INDEX idx_reviews_repository_id ON reviews (repository_id);
CREATE INDEX idx_reviews_repository_created ON reviews (repository_id, created_at);

CREATE TABLE review_comments (
    id              BIGSERIAL PRIMARY KEY,
    review_id       BIGINT        NOT NULL REFERENCES reviews (id) ON DELETE CASCADE,
    file_path       VARCHAR(1024) NOT NULL,
    line_number     INTEGER,
    severity        VARCHAR(32)   NOT NULL,
    category        VARCHAR(32)   NOT NULL,
    message         TEXT          NOT NULL,
    suggested_fix   TEXT,
    CONSTRAINT chk_review_comments_severity CHECK (severity IN ('CRITICAL', 'MAJOR', 'MINOR', 'INFO')),
    CONSTRAINT chk_review_comments_category CHECK (category IN ('BUG', 'SECURITY', 'PERFORMANCE', 'CODE_SMELL', 'STYLE'))
);

CREATE INDEX idx_review_comments_review_id ON review_comments (review_id);
