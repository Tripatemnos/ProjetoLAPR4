package eapli.shodrone.figures.domain;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;
@Getter
@ToString
@Embeddable
public class FigureID implements Comparable<FigureID>, Serializable {
    private String name;
    private Long version;

    private FigureID(String name, Long version) {
        this.name = name;
        this.version = version;
    }

    public static FigureID of(String name, Long version) {
        return new FigureID(name, version);
    }

    protected FigureID() {

    }

    @Override
    public int compareTo(FigureID o) {
        return this.name.compareTo(o.name);
    }

}
