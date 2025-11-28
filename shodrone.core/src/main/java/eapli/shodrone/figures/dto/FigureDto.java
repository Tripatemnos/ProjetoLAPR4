package eapli.shodrone.figures.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.InputStream;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FigureDto {

    private String name;
    private long dslVersion;
   // private Availability availability;
    private String description;
    private long version;
    private String category;
    private List<String> keywords;
    private InputStream sourceCode;
    private boolean decommissioned;

}
