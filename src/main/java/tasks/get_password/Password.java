package tasks.get_password;

public record Password (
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
                CREATED AT: %s
                ---------------------------
                """.formatted(id, title, website, createdAt);
    }
}
