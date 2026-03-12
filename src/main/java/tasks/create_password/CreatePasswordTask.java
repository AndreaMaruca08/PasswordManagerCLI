package tasks.create_password;

import tasks.HttpHelper;
import tasks.Task;

import static tasks.Command.cmd;
import static tasks.TypeOfParam.STRING;

public class CreatePasswordTask extends Task {
    public CreatePasswordTask() {
        super("---CREATE PASSWORD---",
            cmd("create","Crea una password, TITLE WEBSITE RAW_PASSWORD", STRING, STRING, STRING),
            cmd("c","Crea una password, TITLE WEBSITE RAW_PASSWORD", STRING, STRING, STRING)
        );
    }

    @Override
    public String run() throws Exception {
        CreatePasswordReq req = new CreatePasswordReq(getArg(0), getArg(1), getArg(2));

        var resp = HttpHelper.post("/pass/create", req, CreatePasswordResp.class);

        return resp.toString();
    }
}
