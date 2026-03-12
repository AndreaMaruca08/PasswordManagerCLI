package tasks;

import tasks.create_password.CreatePasswordTask;
import tasks.del_password.DeletePasswordTask;
import tasks.help.Help;
import tasks.quit.Quit;
import tasks.get_password.PasswordsTask;
import tasks.login.LoginTask;
import tasks.read_password.ReadPasswordTask;
import tasks.registra.RegistraTask;

import java.util.List;

public final class Tasks {
    private Tasks(){}
    public static final List<Task> TASKS = List.of(
            new LoginTask(),
            new Help(),
            new Quit(),
            new PasswordsTask(),
            new DeletePasswordTask(),
            new ReadPasswordTask(),
            new CreatePasswordTask(),
            new RegistraTask()
    );
}
