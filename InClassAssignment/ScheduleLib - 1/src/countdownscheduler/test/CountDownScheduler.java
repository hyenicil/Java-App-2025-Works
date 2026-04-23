package countdownscheduler.test;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

public abstract class CountDownScheduler {

    private final Timer timer;
    private final Long millisInFuture;
    private final Long countDownInterval;

    private TimerTask createTask() {
        return new TimerTask() {
            long duration;
            @Override
            public void run() {
                if(duration>= millisInFuture) {
                    timer.cancel();
                    onFinish();
                    return;
                }
                duration += countDownInterval;
                onTick(duration);
            }
        };
    }

    protected CountDownScheduler(long durationInFuture, long countDownInterval, TimeUnit timeUnit)
    {
        this(timeUnit.toMillis(durationInFuture), timeUnit.toMillis(countDownInterval));
    }

    protected CountDownScheduler(long millisInFuture, long countDownInterval)
    {
        this.timer = new Timer();
        this.millisInFuture = millisInFuture;
        this.countDownInterval = countDownInterval;
    }

    public abstract void onTick(long remainingMilliseconds);
    public abstract void onFinish();

    public final void start()
    {
        timer.scheduleAtFixedRate(createTask(), 0, countDownInterval);
    }

    public final void cancel()
    {
        timer.cancel();
    }
}