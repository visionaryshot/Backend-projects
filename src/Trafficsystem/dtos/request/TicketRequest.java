package Trafficsystem.dtos.request;

import Trafficsystem.data.models.offence;
import lombok.Data;

@Data
public class TicketRequest {
    private String vehicleId;
    private String officerId;
    private offence offense;


}