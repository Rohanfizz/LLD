package models;

import enums.RateLimiterType;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class RateLimiter {
    protected final RateLimiterConfig config;
    protected final RateLimiterType type;

    public abstract boolean allowRequests(String userId);
}
