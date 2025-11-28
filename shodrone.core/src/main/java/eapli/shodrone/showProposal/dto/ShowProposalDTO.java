package eapli.shodrone.showProposal.dto;

import java.util.UUID;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.List;
import java.util.Arrays;

public class ShowProposalDTO {
    public final UUID id;
    public final String name;
    public final String customerName;
    public final String status;

    public ShowProposalDTO(UUID id, String name, String customerName, String status) {
        this.id = id;
        this.name = name;
        this.customerName = customerName;
        this.status = status;
    }

    public static List<ShowProposalDTO> fromCsv(List<String> lines) {
        if (lines == null) return List.of();
        return lines.stream().map(line -> {
            String[] parts = line.split(";");
            return new ShowProposalDTO(
                UUID.fromString(parts[0]),
                parts[1],
                parts[2],
                parts[3]
            );
        }).collect(Collectors.toList());
    }

    public String toCsv() {
        return id + ";" + name + ";" + customerName + ";" + status;
    }

}
