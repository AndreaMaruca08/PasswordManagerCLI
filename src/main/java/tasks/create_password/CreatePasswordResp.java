package tasks.create_password;

public record CreatePasswordResp (
        int id,
        String title,
        String website,
        String createdAt
){
    @Override
    public String toString() {
        return """
                ID: %d
                TITLE: %s
                WEBSITE: %s
                CREATED_AT: %s
                """.formatted(id, title, website, createdAt);
    }
}
