
package data.models;

import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private Vehicle vehicle;
    private Officer issuedBy;
    private Offense offense;
    private LocalDateTime dateIssued;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Officer getIssuedBy() {
        return issuedBy;
    }

    public void setIssuedBy(Officer issuedBy) {
        this.issuedBy = issuedBy;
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

    public Ticket(int id, Vehicle vehicle, Officer issuedBy, Offense offense, LocalDateTime dateIssued) {
        this.id = id;
        this.vehicle = vehicle;
        this.issuedBy = issuedBy;
        this.offense = offense;
        this.dateIssued = dateIssued;
    }

}