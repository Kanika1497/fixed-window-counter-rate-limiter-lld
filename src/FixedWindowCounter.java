public class FixedWindowCounter {
    private final int maxRequests;
    private final long windowSizeMillis;

    private int currentRequests;
    private long startTimeOfWindow;

    public FixedWindowCounter(int maxRequests, long windowSizeMillis) {
        this.maxRequests = maxRequests;
        this.windowSizeMillis = windowSizeMillis;
        this.currentRequests = 0;
        this.startTimeOfWindow = System.currentTimeMillis();
    }

    public synchronized boolean allowRequests(){
        long currentTimeMillis=System.currentTimeMillis();
        if(currentTimeMillis >= startTimeOfWindow+windowSizeMillis) slideWindow(currentTimeMillis);
        if(currentRequests>=maxRequests) return false;

        currentRequests+=1;
        return true;
    }
    public void slideWindow(long currentTimeMillis){
        currentRequests=0;
        startTimeOfWindow=currentTimeMillis;
    }
}
