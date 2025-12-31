package models.limiters;

import enums.RateLimiterType;
import models.RateLimiter;
import models.RateLimiterConfig;

public class TokenBucketRateLimiter extends RateLimiter {
    public TokenBucketRateLimiter(RateLimiterConfig config) {
        super(config, RateLimiterType.TOKEN_BUCKET);
    }

    @Override
    public boolean allowRequests(String userId) {
        return false;
    }
}
