package dtos.response;


import java.time.Year;
public class VehicleResponse {
    private int id;
    private String name;
    private String model;
    private Year year;
    private String colour;
    private String plateNumber;
    private String chassisNumber;

    public VehicleResponse() {
    }

    public VehicleResponse(int id, String name, String model, Year year, String colour, String plateNumber, String chassisNumber) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.year = year;
        this.colour = colour;
        this.plateNumber = plateNumber;
        this.chassisNumber = chassisNumber;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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