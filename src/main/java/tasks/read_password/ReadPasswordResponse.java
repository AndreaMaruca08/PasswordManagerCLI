package tasks.read_password;

public record ReadPasswordResponse (
        int id,
        String rawPassword
){
    @Override
    public String toString() {
        return """
                ID: %d
                RAW PASSWORD: %s
                """.formatted(id, rawPassword);
    }
}
