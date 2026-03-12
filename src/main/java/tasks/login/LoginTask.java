package tasks.login;

import tasks.HttpHelper;
import tasks.Task;
import tasks.TypeOfParam;

import static tasks.Command.cmd;

public class LoginTask extends Task {
    public LoginTask() {
        super("---LOGIN---",
            cmd("login", "login UTENTE PASSWORD", TypeOfParam.STRING, TypeOfParam.STRING),
            cmd("log", "login UTENTE PASSWORD",TypeOfParam.STRING, TypeOfParam.STRING)
        );
    }

    @Override
    public String run() throws Exception {
        LoginRequest request = new LoginRequest(getArg(0), getArg(1));
        LoginResponse response = HttpHelper.post("/auth/login", request, LoginResponse.class);
        if(response == null)
            return "!!!!LOGIN FAILED!!!!";

        HttpHelper.jwt = response.token();

        return "LOGIN SUCCESFUL";
    }
}
