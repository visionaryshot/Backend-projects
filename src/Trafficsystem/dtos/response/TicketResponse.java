package Trafficsystem.dtos.response;

import Trafficsystem.data.models.offence;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class TicketResponse {
    private String id;
    private String officerName;
    private offence offense;
    private LocalDateTime dateIssued;
}