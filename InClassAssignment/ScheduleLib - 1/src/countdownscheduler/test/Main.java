package countdownscheduler.test;

import countdownscheduler.CountDownScheduler;

import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {
        CountDownScheduler countDownScheduler = new CountDownScheduler(2, 1, TimeUnit.MINUTES) {
            @Override
            public void onTick(long remainingMilliseconds) {
                System.out.println((60000 - remainingMilliseconds)/10000);
            }

            @Override
            public void onFinish() {
                System.out.println("tamamlandi...");
            }
        };

        countDownScheduler.start();
    }
}
