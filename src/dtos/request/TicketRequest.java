package dtos.request;

import data.models.Offense;
import java.time.LocalDateTime;

public class TicketRequest {
    private int vehicleId;
    private int officerId;
    private Offense offense;
    private LocalDateTime dateIssued;

    public TicketRequest() {
    }

    public TicketRequest(int vehicleId, int officerId, Offense offense, LocalDateTime dateIssued) {
        this.vehicleId = vehicleId;
        this.officerId = officerId;
        this.offense = offense;
        this.dateIssued = dateIssued;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
    }

    public int getOfficerId() {
        return officerId;
    }

    public void setOfficerId(int officerId) {
        this.officerId = officerId;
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
