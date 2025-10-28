package com.agencia.social.api;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class InstagramApi {
    public static class Result {
        public final String postId;
        public final Instant publishedAt;

        public Result(String postId, Instant publishedAt) {
            this.postId = postId;
            this.publishedAt = publishedAt;
        }
    }

    public static class Metrics {
        public final int likes;
        public final int comments;
        public final int shares;

        public Metrics(int likes, int comments, int shares) {
            this.likes = likes;
            this.comments = comments;
            this.shares = shares;
        }
    }

    public Result post(String caption, String mediaUrl, Map<String, String> headers) {
        return new Result("ig-" + UUID.randomUUID(), Instant.now());
    }

    public Result schedulePost(String caption, String mediaUrl, Instant when, Map<String, String> headers) {
        return new Result("ig-sch-" + UUID.randomUUID(), when);
    }

    public Metrics getPostMetrics(String postId, Map<String, String> headers) {
        return new Metrics(200, 20, 10);
    }
}


