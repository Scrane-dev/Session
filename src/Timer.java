package src;

import java.time.Instant;
import java.time.Duration;
import java.util.Scanner;

public class Timer {
    static Scanner sc = new Scanner(System.in);
    public static void start() {
        boolean isRunniing = true;
        Instant startTime = Instant.now();
        System.out.println("Timer started.\nTo end the timer press enter.");

        sc.nextLine();
        Instant endTime = Instant.now();
        Duration duration = Duration.between(startTime, endTime);
        long seconds = duration.getSeconds();
        long min = duration.toMinutes(); 
        System.out.println("Your time ran for " + min + ":" + seconds);
    }

}
