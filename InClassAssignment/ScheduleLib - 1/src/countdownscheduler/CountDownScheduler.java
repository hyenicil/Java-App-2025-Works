package countdownscheduler;

/*
* Sınıf Çalışması: Aşağıdaki geri sayım işlemini yapan CountDownScheduler isimli sınıfı public bölümünü değiştirmeden
* SchedulerLib içerisinde yazınız.
*
* Açıklamalar:
*Sınıfın ctor'ları ilgili parametrelere göre geri sayımın her adımında onTick metodunu çağıracaktır. Geri sayım
*tamamlandığında ise onFinish metodu çağrılacaktır. onTick metoduna kalan milisaniye sayısı argüman olarak
*geçilecektir. Örnek bir kullanım şu şekildedir:
*
* new CountDownScheduler(10000, 1000) {
       public void onTick(long ms)
       {
           //Her saniyede bir çağrılacak ve kalan zaman (milisaniye cinsinden) argüman olarak geçilmiş olacak
       }

       public void onFinish()
       {
           //10 saniye sonunda yani geri sayım tamamlandığında çağrılacak
       }
   }.start();
*
* Başka bir örnek bir kullanım şu şekildedir:
* new CountDownScheduler(10, 1, TimeUnit.SECONDS) {
       public void onTick(long ms)
       {
           //Her saniyede bir çağrılacak ve kalan zaman (milisaniye cinsinden) argüman olarak geçilmiş olacak
       }

       public void onFinish()
       {
           //10 saniye sonunda yani geri sayım tamamlandığında çağrılacak
       }
   }.start();
*
* Sınıfı Timer sınıfını kullanarak yazınız
* Sınıfı bir CountDownScheduler nesnesi ile yalnızca bir kez geri sayım yapacak şekilde yazınız.
* */

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

public abstract class CountDownScheduler {

    private final Timer timer;
    private final Long milisInFuture;
    private final Long countDownScheduler;

    private TimerTask createTimerTask() {
        return new TimerTask() {
            long duration;
            @Override
            public void run() {
                if(duration >= milisInFuture) {
                    timer.cancel();
                    onFinish();
                    return;
                }
                duration += countDownScheduler;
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
        this.milisInFuture = millisInFuture;
        this.countDownScheduler = countDownInterval;
        this.timer = new Timer();
    }

    public abstract void onTick(long remainingMilliseconds);
    public abstract void onFinish();

    public final void start()
    {
        timer.scheduleAtFixedRate(createTimerTask(), 0, countDownScheduler);
    }

    public final void cancel()
    {
        throw new UnsupportedOperationException("Not yet implemented.");
    }
}
