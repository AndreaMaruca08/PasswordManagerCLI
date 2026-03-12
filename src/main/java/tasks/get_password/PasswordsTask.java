package tasks.get_password;

import tasks.HttpHelper;
import tasks.Task;

import static tasks.Command.cmd;

public class PasswordsTask extends Task {
    public PasswordsTask() {
        super("---PASSWORDS---",
                cmd("passwords","mostra tutte le password"),
                cmd("pass", "mostra tutte le password"),
                cmd("all", "mostra tutte le password")
        );
    }

    @Override
    public String run() throws Exception {
        Password[] response = HttpHelper.get("/pass/passwords", Password[].class);

        StringBuilder result = new StringBuilder();
        for (Password password : response) {
            result.append(password.toString());
        }
        return result.toString();
    }
}
