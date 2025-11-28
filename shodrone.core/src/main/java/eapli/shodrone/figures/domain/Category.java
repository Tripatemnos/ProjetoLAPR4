package eapli.shodrone.figures.domain;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "category",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"name"})
        }
)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Category implements Serializable {

    @Id
    @Column(name = "name", nullable = false, unique = true, length = 50)
    @EqualsAndHashCode.Include
    private String name;

    @Enumerated(EnumType.STRING)
    private CategoryStatus status;



    public static Category of(final String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Category name cannot be null or blank.");
        }
        return Category.builder()
                .name(name.trim().toLowerCase())
                .status(CategoryStatus.ACTIVE)
                .build();
    }

    public void activate() {
        if (isActive()) {
            throw new IllegalStateException("Category is already active.");
        }
        this.status = CategoryStatus.ACTIVE;
    }

    public void deactivate() {
        if (!isActive()) {
            throw new IllegalStateException("Category is already inactive.");
        }
        this.status = CategoryStatus.INACTIVE;
    }

    public boolean isActive() {
        return status==CategoryStatus.ACTIVE;
    }

    public boolean sameAs(final Object other) {
        return this.equals(other);
    }

    public String identity() {
        return name;
    }
}
