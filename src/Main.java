import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static int check() throws FileNotFoundException {
        apptbook[] times = new AppointmentBook[1000];
        File f = new File("Schedules.txt");
        Scanner s = new Scanner(f);

        while(s.hasNextLine()) {
            string[] free = new string[480];
            for (int i = 0; i < free.length; i++){
                free[i] = s.next
            }
        }
    }
}