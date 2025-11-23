package controller;

import dtos.request.TicketRequest;
import dtos.response.TicketResponse;
import services.TicketService;

public class TicketController {
    TicketService ticketService;

    public TicketResponse issueTicket(TicketRequest request) {
        return ticketService.issueTicket(request);
    }


}
