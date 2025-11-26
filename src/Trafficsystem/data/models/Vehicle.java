package Trafficsystem.data.models;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;


@Data
@Document("Vehicle")
public class Vehicle {
    @Id
    private String id;
    private String chasisNUmber;
    private String name;
    private String model;
    private String year;
    private String colour;
    private String plateNumber;
    private Owner owner;
    private List<Ticket> tickets = new ArrayList<>();
    private String chassisNumber;
}
