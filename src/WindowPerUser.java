import java.util.concurrent.ConcurrentHashMap;

public class WindowPerUser {
    private final int maxRequests;
    private final long windowSizeMillis;
    private final ConcurrentHashMap<String , FixedWindowCounter> windows;

    public WindowPerUser(int maxRequests, long windowSize) {
        this.maxRequests = maxRequests;
        this.windowSizeMillis = windowSize*1000L;
        this.windows = new ConcurrentHashMap<>();
    }
    public boolean allowRequest(String userId){
        windows.putIfAbsent(userId,new FixedWindowCounter(maxRequests,windowSizeMillis));
        return windows.get(userId).allowRequests();
    }
}
