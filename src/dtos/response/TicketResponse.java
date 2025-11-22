package dtos.response;

import data.models.Offense;

import java.time.LocalDateTime;

public class TicketResponse {
    private int id;
    private int vehicleId;
    private String vehiclePlateNumber;
    private int officerId;
    private String officerName;
    private Offense offense;
    private LocalDateTime dateIssued;

    public TicketResponse() {
    }

    public TicketResponse(int id, int vehicleId, String vehiclePlateNumber, int officerId, String officerName, Offense offense, LocalDateTime dateIssued) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.vehiclePlateNumber = vehiclePlateNumber;
        this.officerId = officerId;
        this.officerName = officerName;
        this.offense = offense;
        this.dateIssued = dateIssued;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehiclePlateNumber() {
        return vehiclePlateNumber;
    }

    public void setVehiclePlateNumber(String vehiclePlateNumber) {
        this.vehiclePlateNumber = vehiclePlateNumber;
    }

    public int getOfficerId() {
        return officerId;
    }

    public void setOfficerId(int officerId) {
        this.officerId = officerId;
    }

    public String getOfficerName() {
        return officerName;
    }

    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }

    public Offense getOffense() {
        return offense;
    }

    public void setOffense(Offense offense) {
        this.offense = offense;
    }

    public LocalDateTime getDateIssued() {
        return dateIssued;
    }

    public void setDateIssued(LocalDateTime dateIssued) {
        this.dateIssued = dateIssued;
    }
}