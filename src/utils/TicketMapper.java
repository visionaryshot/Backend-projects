

package utils;

import dtos.request.TicketRequest;
import dtos.response.TicketResponse;
import data.models.Ticket;
import data.models.Officer;
import data.models.Vehicle;

public class TicketMapper {
    public static Ticket toModel(TicketRequest request, Vehicle vehicle, Officer officer) {
        Ticket ticket = new Ticket(0, vehicle, officer, request.getOffense(), request.getDateIssued());
        return ticket;
    }


    public static TicketResponse toResponse(Ticket ticket) {
        TicketResponse response = new TicketResponse();
        response.setId(ticket.getId());

        if (ticket.getVehicle() != null) {
            response.setVehicleId(ticket.getVehicle().getId());
            response.setVehiclePlateNumber(ticket.getVehicle().getPlateNumber());
        }

        if (ticket.getIssuedBy() != null) {
            response.setOfficerId(ticket.getIssuedBy().getId());
            response.setOfficerName(ticket.getIssuedBy().getName());
        }

        response.setOffense(ticket.getOffense());
        response.setDateIssued(ticket.getDateIssued());

        return response;
    }
}