package com.agencia.social.api;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class LinkedInApi {
    public static class Result {
        public final String shareId;
        public final Instant publishedAt;

        public Result(String shareId, Instant publishedAt) {
            this.shareId = shareId;
            this.publishedAt = publishedAt;
        }
    }

    public static class Metrics {
        public final int reactions;
        public final int comments;
        public final int reshares;

        public Metrics(int reactions, int comments, int reshares) {
            this.reactions = reactions;
            this.comments = comments;
            this.reshares = reshares;
        }
    }

    public Result share(String text, String mediaUrl, Map<String, String> headers) {
        return new Result("li-" + UUID.randomUUID(), Instant.now());
    }

    public Result scheduleShare(String text, String mediaUrl, Instant when, Map<String, String> headers) {
        return new Result("li-sch-" + UUID.randomUUID(), when);
    }

    public Metrics getShareMetrics(String shareId, Map<String, String> headers) {
        return new Metrics(50, 12, 4);
    }
}


