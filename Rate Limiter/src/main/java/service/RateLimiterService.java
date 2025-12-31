package service;

import enums.RateLimiterType;
import enums.UserTier;
import factories.RateLimiterFactory;
import models.RateLimiter;
import models.RateLimiterConfig;
import models.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RateLimiterService {
    private final Map<UserTier, RateLimiter> rateLimiterMap = new HashMap<>();

    public RateLimiterService() {
        rateLimiterMap.put(
                UserTier.FREE,
                RateLimiterFactory.createRateLimiter(
                        RateLimiterType.SLIDING_WINDOW_LOG,
                        new RateLimiterConfig(60, 10)
                )
        );

        rateLimiterMap.put(
                UserTier.PREMIUM,
                RateLimiterFactory.createRateLimiter(
                        RateLimiterType.SLIDING_WINDOW_LOG,
                        new RateLimiterConfig(60, 100)
                )
        );
    }

    public boolean allowRequest(User user) {
        RateLimiter limiter = rateLimiterMap.get(user.getTier());
        if (Objects.isNull(limiter)) {
            throw new IllegalArgumentException("No limiter configured for this tier: " + user.getTier());
        }
        return limiter.allowRequests(user.getUserId());
    }
}
