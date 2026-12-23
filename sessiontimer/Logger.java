package sessiontimer;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

public class Logger {
    public static void log(String time) {
        try {
            File log = new File("log.txt");
            if (log.createNewFile()) {
                System.out.printf("%s file has been created.\n", log);
            }
            FileWriter writeLog = new FileWriter(log, true);
            writeLog.write(time + "\n");
            writeLog.close();
        } catch (IOException e) {
            System.out.println("An error occured");
        }
    }

    public static void readLog() {
        File log = new File("log.txt");
        try (Scanner reader = new Scanner(log)) {
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("There is currently no log file, run a session and try again.");
        }
    }

}