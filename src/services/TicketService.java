package services;

import dtos.request.SettleTicketRequest;
import dtos.request.TicketRequest;
import dtos.request.ViewTicketRequest;
import dtos.response.SettleTicketResponse;
import dtos.response.TicketResponse;
import dtos.response.ViewTicketResponse;

import java.util.List;

public interface TicketService {
    TicketResponse issueTicket(TicketRequest request);
    ViewTicketResponse viewTickets(ViewTicketRequest request);
    SettleTicketResponse settleTicket(SettleTicketRequest request);
//    TicketResponse findTicketById(int id);
//    TicketResponse updateTicket(int id, TicketRequest request);
//    void deleteTicket(int id);
//    List<TicketResponse> getAllTickets();
//    long getTicketCount();
}
