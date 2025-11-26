package Trafficsystem.dtos.request;


import lombok.Data;

import java.time.Year;
@Data
public class VehicleRequest {
    private String name;
    private String model;
    private String year;
    private String colour;
    private String ownerName;
    private String ownerAddress;
    private String ownerPhone;
}
