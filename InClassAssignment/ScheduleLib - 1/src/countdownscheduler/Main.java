package countdownscheduler;

import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

     CountDownSchedulerEx countDownSchedulerEx = new CountDownSchedulerEx(5, 1, TimeUnit.SECONDS) {
         @Override
         public void onStart() {
             System.out.println("<<<<<<<<<ZAMAN BASLADI>>>>>>>>");
         }

         @Override
         public void onTick(long remainingMilliseconds) {
             System.out.println((5000 - remainingMilliseconds)/1000);
         }

         @Override
         public void onFinish() {
             System.out.println("<<<<<<<<<BITTIIIII>>>>>>>>");

         }
     };

     countDownSchedulerEx.startX();

    }
}
