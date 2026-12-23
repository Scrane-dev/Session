package sessiontimer;

import java.time.Instant;
import java.time.LocalDate;
import java.time.DateTimeException;
import java.time.Duration;
import java.util.Scanner;

public class Timer {
    private Timer() {

    }

    static Scanner sc = new Scanner(System.in);

    public static void start() {
        Instant startTime = Instant.now();
        System.out.println("\nTimer started.\nTo end the timer press enter.\n");
        TimerDisplay timerDisplayInst = new TimerDisplay(startTime);
        Thread timerDisplayThread = new Thread(timerDisplayInst);

        timerDisplayThread.start();

        sc.nextLine();
        timerDisplayInst.stop();

        Instant endTime = Instant.now();
        Duration duration = Duration.between(startTime, endTime);

        long seconds = duration.getSeconds() % 60;
        long min = duration.toMinutes();
        String date = LocalDate.now().toString();

        String total = String.format("%s %02d:%02d", date, min, seconds);
        Logger.log(total);
        System.out.printf("\rYour time ran for %02d:%02d%n", min, seconds);
        System.out.println();

    }

}