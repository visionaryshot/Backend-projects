package dtos.request;

import data.models.offence;
import java.time.LocalDateTime;

public class TicketRequest {
    private int vehicleId;
    private int officerId;
    private offence offense;
    

    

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

    public offence getOffense() {
        return offense;
    }

    public void setOffense(offence offense) {
        this.offense = offense;
    }


    
}
