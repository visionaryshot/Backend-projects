package Trafficsystem.dtos.response;

import lombok.Data;

@Data
public class SettleTicketResponse {
    String ticketId;
    String offence;
    String hasPaid;
}
