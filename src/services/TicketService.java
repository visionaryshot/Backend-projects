package services;

import dtos.request.TicketRequest;
import dtos.response.TicketResponse;

import java.util.List;

public interface TicketService {
    TicketResponse issueTicket(TicketRequest request);
    TicketResponse findTicketById(int id);
    TicketResponse updateTicket(int id, TicketRequest request);
    void deleteTicket(int id);
    List<TicketResponse> getAllTickets();
    long getTicketCount();
}
