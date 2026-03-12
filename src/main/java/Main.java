import tasks.BadResponse;
import tasks.Task;

import java.util.Scanner;

import static tasks.Tasks.TASKS;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.print("pw > ");
            String command = scanner.nextLine();
            try {
                for (Task task : TASKS)
                    if(task.isValid(command)) System.out.println(task.run());

            }catch (BadResponse ex){
                System.out.println(ex.getMessage());
            }catch (Exception e){
                System.out.println("ERRORE INASPETTATO: " + e.getMessage());
                System.exit(1);
            }
        }
    }
}
