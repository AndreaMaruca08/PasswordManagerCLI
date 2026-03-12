package tasks.registra;

import tasks.HttpHelper;
import tasks.Task;

import static tasks.Command.cmd;
import static tasks.TypeOfParam.STRING;

public class RegistraTask extends Task {

    public RegistraTask() {
        super("---REGISTRA---",
                cmd("registra", "registra un utente", STRING, STRING),
                cmd("reg", "registra un utente", STRING, STRING)
        );
    }

    @Override
    public String run() throws Exception {
        String username = getArg(0);
        String password = getArg(1);

        RegistraReq req = new RegistraReq(username, password);
        RegistraResponse resp = HttpHelper.post("/users/create", req, RegistraResponse.class);

        return """
                Registrazione avvenuta con successo!
                ID: %d
                Nome: %s
                """.formatted(resp.id(), resp.name());
    }
}
