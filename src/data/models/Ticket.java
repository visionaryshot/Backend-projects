
package data.models;

import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private Vehicle vehicle;
    private Officer issuedBy;
    private offence offense;
    private LocalDateTime dateIssued = LocalDateTime.now();
    private boolean hasPaid;

    public boolean isHasPaid() {
        return hasPaid;
    }

    public void setHasPaid(boolean hasPaid) {
        this.hasPaid = hasPaid;
    }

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

    public offence getOffense() {
        return offense;
    }

    public void setOffense(offence offense) {
        this.offense = offense;
    }

    public LocalDateTime getDateIssued() {
        return dateIssued;
    }

    public void setDateIssued(LocalDateTime dateIssued) {
        this.dateIssued = dateIssued;
    }



}