package src;

import java.time.Instant;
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
        // timerDisplayThread.interrupt();
        Instant endTime = Instant.now();
        Duration duration = Duration.between(startTime, endTime);
        long seconds = duration.getSeconds() % 60;
        long min = duration.toMinutes();
        String dateTimeRecord = duration.toString();
        String total = String.format("%02d:%02d", min, seconds);
        Logger.log(dateTimeRecord);
        System.out.printf("\rYour time ran for %s%n", total);
        System.out.println();

    }

}