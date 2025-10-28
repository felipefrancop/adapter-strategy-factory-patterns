package com.agencia.social.api;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class TikTokApi {
    public static class Result {
        public final String videoId;
        public final Instant publishedAt;

        public Result(String videoId, Instant publishedAt) {
            this.videoId = videoId;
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

    public Result publishVideo(String caption, String mediaUrl, Map<String, String> headers) {
        return new Result("tt-" + UUID.randomUUID(), Instant.now());
    }

    public Result scheduleVideo(String caption, String mediaUrl, Instant when, Map<String, String> headers) {
        return new Result("tt-sch-" + UUID.randomUUID(), when);
    }

    public Metrics getVideoMetrics(String videoId, Map<String, String> headers) {
        return new Metrics(300, 40, 25);
    }
}


