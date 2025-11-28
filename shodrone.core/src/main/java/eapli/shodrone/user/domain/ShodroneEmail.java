package eapli.shodrone.user.domain;

public class ShodroneEmail {
    private final String email;

    public ShodroneEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "ShodroneEmail{" +
                "email='" + email + '\'' +
                '}';
    }
}
