package models.limiters;

import enums.RateLimiterType;
import models.RateLimiter;
import models.RateLimiterConfig;

public class FixedWindowRateLimiter extends RateLimiter {

    public FixedWindowRateLimiter(RateLimiterConfig config) {
        super(config, RateLimiterType.FIXED_WINDOW);
    }

    @Override
    public boolean allowRequests(String userId) {
        return false;
    }
}
