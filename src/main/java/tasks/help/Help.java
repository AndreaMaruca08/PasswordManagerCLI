package tasks.help;

import tasks.Task;
import tasks.Tasks;

import static tasks.Command.cmd;

public class Help extends Task {

    public Help() {
        super("---HELP---",
            cmd("help", "mostra tutte le possibili comandi"),
            cmd("h", "mostra tutte le possibili comandi"),
            cmd("--help", "mostra tutte le possibili comandi")
        );
    }

    @Override
    public String run(){
        StringBuilder sb = new StringBuilder();
        for(Task task : Tasks.TASKS) sb.append(task.getHelp());
        return sb.toString();
    }
}
