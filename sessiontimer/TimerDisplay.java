package sessiontimer;

import java.time.Instant;
import java.time.Duration;

public class TimerDisplay implements Runnable {
    private Instant startTime;
    private Long min;
    private Long sec;
    private boolean running;

    public TimerDisplay(Instant startTime) {
        this.startTime = startTime;
    }

    public void printTimer(Instant startTime) {
        this.startTime = startTime;
        Instant runTime = Instant.now();
        Duration inTime = Duration.between(startTime, runTime);
        sec = inTime.getSeconds() % 60;
        min = inTime.toMinutes();
        // System.out.printf("Run time: %02d:%02d", min, sec);
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        running = true;
        printTimer(startTime);
        while (running) {
            try {
                printTimer(startTime);
                System.out.printf("\rRun time: %02d:%02d", min, sec);
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
        System.out.println();
    }

}
