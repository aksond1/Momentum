public class User {

    private String username;

    public User(String username) {
        this.username = validateUsername(username);
    }

    public String getUsername() {
        return username;
    }

    private String validateUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        return username.trim();
    }
}
