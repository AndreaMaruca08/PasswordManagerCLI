package tasks.del_password;

public record DeleteResponse(
        String data
) {
    @Override
    public String toString() {
        return "RES: " + data;
    }
}
