package alarm;/*
* Sınıfın LocalTime parametreli ctor'u ile yaratılan nesne için, aldığı zaman geldiğinde start metodu ile verilen
* callback'e ilişkin metot çağrılacaktır.Sınıfın LocalDateTime parametreli ctor'u ile yaratılan nesne için, aldığı
* tarih-zaman geldiğinde start metodu ile verilen callback'e ilişkin metot çağrılacaktır. Sınıfın LocalDate parametreli
* ctor'u ile yaratılan nesne için, aldığı tarih geldiğinde (geceyarısı) geldiğinde start metodu ile verilen callback'e
* ilişkin metot çağrılacaktır. Sınıf tarihin, zamanın ya da tarih zamanın geçmiş olup olmadığını kontrol etmeyecektir.
 * cancel metodu alarm.Alarm'ı iptal eder.
* */

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Timer;
import java.util.TimerTask;

public class Alarm {

    private final LocalDateTime targetLocalDateTime;

    private final Timer m_timer;

    public TimerTask create(TimerTask task) {

        return new TimerTask() {
            @Override
            public void run() {
                var now = LocalDateTime.now();

                if(now.isBefore(targetLocalDateTime))
                    return;

                task.run();
                m_timer.cancel();
            }
        };
    }

    public Alarm(LocalTime time)
    {
        this(time.atDate(LocalDate.now()));
    }

    public Alarm(LocalDateTime dateTime)
    {
        this.targetLocalDateTime = dateTime;
        this.m_timer = new Timer();
    }

    public Alarm(LocalDate date)
    {
        this(date.atTime(0,0));
    }

    public void start(TimerTask timerTask)
    {
        m_timer.scheduleAtFixedRate(create(timerTask), 0, 1000);
    }

    public void cancel()
    {
        m_timer.cancel();
    }
}