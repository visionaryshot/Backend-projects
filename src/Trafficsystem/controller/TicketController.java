package Trafficsystem.controller;

import Trafficsystem.dtos.request.SettleTicketRequest;
import Trafficsystem.dtos.request.TicketRequest;
import Trafficsystem.dtos.request.ViewTicketRequest;
import Trafficsystem.dtos.response.SettleTicketResponse;
import Trafficsystem.dtos.response.TicketResponse;
import Trafficsystem.dtos.response.ViewTicketResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import Trafficsystem.services.TicketService;

@RestController
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @PostMapping("/Issue")
    public TicketResponse ticketResponse(TicketRequest  ticketRequest) {
        return  ticketService.issueTicket(ticketRequest);
    }
    @PostMapping("/Ssettle")
    public SettleTicketResponse settleTicketResponse(SettleTicketRequest settleTicketRequest) {
        return  ticketService.settleTicket(settleTicketRequest);
    }
    @GetMapping("/View")
    public ViewTicketResponse viewTicketResponse(ViewTicketRequest viewTicketRequest) {
        return ticketService.viewTickets(viewTicketRequest);
    }
}

