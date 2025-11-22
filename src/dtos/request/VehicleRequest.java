package dtos.request;


import java.time.Year;

public class VehicleRequest {
    private String name;
    private String model;
    private Year year;
    private String colour;
    private String plateNumber;
    private String chassisNumber;

    public VehicleRequest() {
    }

    public VehicleRequest(String name, String model, Year year, String colour, String plateNumber, String chassisNumber) {
        this.name = name;
        this.model = model;
        this.year = year;
        this.colour = colour;
        this.plateNumber = plateNumber;
        this.chassisNumber = chassisNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Year getYear() {
        return year;
    }

    public void setYear(Year year) {
        this.year = year;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }
}
