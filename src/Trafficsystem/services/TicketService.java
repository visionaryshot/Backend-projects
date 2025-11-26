package Trafficsystem.services;

import Trafficsystem.dtos.request.SettleTicketRequest;
import Trafficsystem.dtos.request.TicketRequest;
import Trafficsystem.dtos.request.ViewTicketRequest;
import Trafficsystem.dtos.response.SettleTicketResponse;
import Trafficsystem.dtos.response.TicketResponse;
import Trafficsystem.dtos.response.ViewTicketResponse;

public interface TicketService {
    TicketResponse issueTicket(TicketRequest request);
    ViewTicketResponse viewTickets(ViewTicketRequest request);
    SettleTicketResponse settleTicket(SettleTicketRequest request);

}
