-- Drop old post-based schema
DROP TABLE IF EXISTS post_tags CASCADE;
DROP TABLE IF EXISTS comments CASCADE;
DROP TABLE IF EXISTS posts CASCADE;

-- BaseThread (JOINED inheritance parent)
CREATE TABLE threads (
    id         BIGSERIAL PRIMARY KEY,
    type       VARCHAR(50) NOT NULL,
    title      VARCHAR(255) NOT NULL,
    content    TEXT NOT NULL,
    created_by VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Article (일반 게시글)
CREATE TABLE articles (
    id         BIGINT PRIMARY KEY REFERENCES threads(id) ON DELETE CASCADE,
    status     VARCHAR(50) NOT NULL DEFAULT 'published',
    view_count INTEGER NOT NULL DEFAULT 0
);

-- Recruitment (모집글)
CREATE TABLE recruitments (
    id                   BIGINT PRIMARY KEY REFERENCES threads(id) ON DELETE CASCADE,
    classroom_id         BIGINT,
    max_participants     INTEGER,
    goal_participants    INTEGER,
    current_participants INTEGER NOT NULL DEFAULT 0,
    recruitment_status   VARCHAR(50) NOT NULL DEFAULT 'open',
    deadline             TIMESTAMP
);

-- Question (지식인)
CREATE TABLE questions (
    id                 BIGINT PRIMARY KEY REFERENCES threads(id) ON DELETE CASCADE,
    is_resolved        BOOLEAN NOT NULL DEFAULT FALSE,
    accepted_answer_id BIGINT,
    bounty_points      INTEGER NOT NULL DEFAULT 0,
    view_count         INTEGER NOT NULL DEFAULT 0
);

-- Inquiry (문의)
CREATE TABLE inquiries (
    id             BIGINT PRIMARY KEY REFERENCES threads(id) ON DELETE CASCADE,
    inquiry_type   VARCHAR(100) NOT NULL,
    status         VARCHAR(50) NOT NULL DEFAULT 'pending',
    admin_response TEXT,
    responded_at   TIMESTAMP,
    responded_by   VARCHAR(255)
);

-- Comment (댓글 - 독립 테이블)
CREATE TABLE comments (
    id          BIGSERIAL PRIMARY KEY,
    thread_id   BIGINT NOT NULL REFERENCES threads(id) ON DELETE CASCADE,
    created_by  VARCHAR(255) NOT NULL,
    content     TEXT NOT NULL,
    is_accepted BOOLEAN NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

ALTER TABLE questions
    ADD CONSTRAINT fk_questions_accepted_answer FOREIGN KEY (accepted_answer_id) REFERENCES comments(id);

CREATE INDEX idx_threads_type ON threads(type);
CREATE INDEX idx_threads_created_by ON threads(created_by);
CREATE INDEX idx_comments_thread_id ON comments(thread_id);
