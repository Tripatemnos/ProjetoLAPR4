package eapli.shodrone.showProposal.dto;

import java.util.Map;
import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

public class ShowDetailsDTO {
    public final UUID id;
    public final String name;
    public final String customerName;
    public final String status;
    public final String description;
    public final String dateTime;
    public final int duration;
    public final int numberOfDrones;
    public final Map<String, Integer> droneModels;
    public final List<String> figures;
    public final String address;

    public ShowDetailsDTO(UUID id, String name, String customerName, String status, String description, String dateTime, int duration, int numberOfDrones, Map<String, Integer> droneModels, List<String> figures, String address) {
        this.id = id;
        this.name = name;
        this.customerName = customerName;
        this.status = status;
        this.description = description;
        this.dateTime = dateTime;
        this.duration = duration;
        this.numberOfDrones = numberOfDrones;
        this.droneModels = droneModels;
        this.figures = figures;
        this.address = address;
    }

    public String toCsv() {
        return id + ";" + name + ";" + customerName + ";" + status + ";" + description + ";" + dateTime + ";" + duration + ";" + numberOfDrones + ";" +
                (droneModels != null ? droneModels.entrySet().stream().map(e -> e.getKey() + ":" + e.getValue()).collect(Collectors.joining(",")) : "") + ";" +
                (figures != null ? String.join(",", figures) : "") + ";" + address;
    }
}

