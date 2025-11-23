package dtos.response;

import data.models.offence;

import java.time.LocalDateTime;

public class TicketResponse {
    private int id;
    private String officerName;
    private offence offense;
    private LocalDateTime dateIssued;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOfficerName() {
        return officerName;
    }

    public void setOfficerName(String officerName) {
        this.officerName = officerName;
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