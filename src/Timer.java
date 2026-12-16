package src;

import java.time.Instant;
import java.time.Duration;
import java.util.Scanner;

public class Timer {
    static Scanner sc = new Scanner(System.in);

    public static void start() {
        Instant startTime = Instant.now();
        System.out.println("\nTimer started.\nTo end the timer press enter.\n");

        sc.nextLine();
        Instant endTime = Instant.now();
        Duration duration = Duration.between(startTime, endTime);
        long seconds = duration.getSeconds() % 60;
        long min = duration.toMinutes();
        String total = String.format("%02d:%02d", min, seconds);
        Logger.log(total);
        System.out.printf("\nYour time ran for %s\n", total);
    }

}