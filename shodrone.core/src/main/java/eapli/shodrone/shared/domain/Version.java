package eapli.shodrone.shared.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import lombok.*;

import java.util.Objects;
import java.util.regex.Pattern;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class Version {

    @Column(name = "version1", nullable = false)
    private String version;

    private static final Pattern VERSION_PATTERN = Pattern.compile("\\d+\\.\\d+\\.\\d+");

    public static Version of(String version) {
        if (version == null || !VERSION_PATTERN.matcher(version).matches()) {
            throw new IllegalArgumentException("Version must be in format x.x.x (e.g., 1.0.0)");
        }
        return new Version(version);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Version that = (Version) o;
        return Objects.equals(version, that.version);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version);
    }
}