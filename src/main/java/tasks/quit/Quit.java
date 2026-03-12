package tasks.quit;
import tasks.Task;

import static tasks.Command.cmd;

public class Quit extends Task {
    public Quit() {
        super("---QUIT---",
                cmd("q", "esci"),
                cmd("quit", "esci"),
                cmd("exit", "esci")
        );
    }

    @Override
    public String run() {
        System.exit(0);
        return "Quitting...";
    }
}
