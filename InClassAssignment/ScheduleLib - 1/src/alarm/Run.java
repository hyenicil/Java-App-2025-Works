package alarm;

import java.time.LocalDateTime;
import java.util.TimerTask;

public class Run {

    public static void main(String[] args) {
        TimerTask task =
                new TimerTask() {
                    @Override
                    public void run() {
                        System.out.println("Zaman Doldu...");
                    }
                };

        Alarm alarm = new Alarm(LocalDateTime.now().plusSeconds(12));
        alarm.start(task);
    }
}
