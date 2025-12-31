import enums.UserTier;
import models.User;
import service.RateLimiterService;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        RateLimiterService rateLimiterService = new RateLimiterService();

        User freeUser = new User("user1", UserTier.FREE);
        User premiumUser = new User("user2", UserTier.PREMIUM);

        for(int i = 0;i<20;i++){
            boolean allowed = rateLimiterService.allowRequest(freeUser);
            System.out.println("Request "+i+" for free user: "+(allowed?"ALLOWED":"BLOCKED"));
            Thread.sleep(100);
        }

        for(int i = 0;i<200;i++){
            boolean allowed = rateLimiterService.allowRequest(premiumUser);
            System.out.println("Request "+i+" for premium user: "+(allowed?"ALLOWED":"BLOCKED"));
            Thread.sleep(100);
        }
    }
}
