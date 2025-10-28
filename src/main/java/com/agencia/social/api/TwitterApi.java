package com.agencia.social.api;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class TwitterApi {
    public static class Result {
        public final String tweetId;
        public final Instant publishedAt;

        public Result(String tweetId, Instant publishedAt) {
            this.tweetId = tweetId;
            this.publishedAt = publishedAt;
        }
    }

    public static class Metrics {
        public final int likes;
        public final int replies;
        public final int retweets;

        public Metrics(int likes, int replies, int retweets) {
            this.likes = likes;
            this.replies = replies;
            this.retweets = retweets;
        }
    }

    public Result postTweet(String text, String mediaUrl, Map<String, String> headers) {
        // Simula uma chamada real à API
        return new Result("tw-" + UUID.randomUUID(), Instant.now());
    }

    public Result scheduleTweet(String text, String mediaUrl, Instant when, Map<String, String> headers) {
        return new Result("tw-sch-" + UUID.randomUUID(), when);
    }

    public Metrics getTweetMetrics(String tweetId, Map<String, String> headers) {
        return new Metrics(123, 45, 67);
    }
}


