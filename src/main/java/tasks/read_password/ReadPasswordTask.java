package tasks.read_password;

import tasks.HttpHelper;
import tasks.Task;

import static tasks.Command.cmd;
import static tasks.TypeOfParam.INT;

public class ReadPasswordTask extends Task {

    public ReadPasswordTask() {
        super("---READ---",
            cmd("read", "mostra la vera password di un ID", INT),
            cmd("r", "mostra la vera password di un ID", INT),
            cmd("readPassword", "mostra la vera password di un ID", INT)
        );
    }

    @Override
    public String run() throws Exception {
        int id = getIntArg(0);

        ReadPasswordResponse response = HttpHelper.get("/pass/rawPassword/" + id, ReadPasswordResponse.class);

        return response.toString();

    }
}
