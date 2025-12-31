package models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RateLimiterConfig {
    private final int windowInSeconds;
    private final int maxRequests;
}
