package factories;

import enums.RateLimiterType;
import models.RateLimiter;
import models.RateLimiterConfig;
import models.limiters.FixedWindowRateLimiter;
import models.limiters.SlidingWindowLogRateLimiter;
import models.limiters.TokenBucketRateLimiter;

public class RateLimiterFactory {
    public static RateLimiter createRateLimiter(RateLimiterType algo, RateLimiterConfig config) {
        return switch (algo) {
            case TOKEN_BUCKET -> new TokenBucketRateLimiter(config);
            case FIXED_WINDOW -> new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW_LOG -> new SlidingWindowLogRateLimiter(config);
            default -> throw new IllegalArgumentException("Unknown algorithm: " + algo);
        };
    }
}
