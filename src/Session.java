package src;

import java.util.Scanner;

public class Session {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println(
                    "What would you like to do? (Press the corresponding number)\n1. Start new timer.\n2. Check prior timers.(WIP)\n3. Quit.\n");
            int userInput = sc.nextInt();
            switch (userInput) {
                case 1:
                    Timer.start();
                    break;
                case 2:
                    running = false;
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Incorrect option, try again.");
            }

        }
        sc.close();
    }
}
