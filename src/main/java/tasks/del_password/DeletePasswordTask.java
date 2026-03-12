package tasks.del_password;

import tasks.HttpHelper;
import tasks.Task;

import static tasks.Command.cmd;
import static tasks.TypeOfParam.INT;

public class DeletePasswordTask extends Task {
    public DeletePasswordTask() {
        super("---DELETE PASSWORD---",
                cmd("del", "elimina una password",INT),
                cmd("delete", "elimina una password", INT)
        );
    }

    @Override
    public String run() throws Exception {
        int id = getIntArg(0);

        DeleteResponse response = HttpHelper.delete("/pass/delete/" + id, DeleteResponse.class);

        return response.toString();
    }
}
