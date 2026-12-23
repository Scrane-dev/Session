package sessiontimer;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Session {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println(
                    "What would you like to do? (Press the corresponding number)\n1. Start new timer.\n2. Check prior timers.\n3. Quit.\n");

            try {
                int userInput = sc.nextInt();
                sc.nextLine();
                switch (userInput) {
                    case 1:
                        Timer.start();
                        break;
                    case 2:
                        Logger.readLog();
                        break;
                    case 3:
                        running = false;
                        break;
                    default:
                        System.out.println("Incorrect option, try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Incorrect option, try again.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
