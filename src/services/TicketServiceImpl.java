package services;

import data.models.Officer;
import data.models.Ticket;
import data.models.Vehicle;
import data.repositories.OfficerRepository;
import data.repositories.TicketRepository;
import data.repositories.VehicleRepository;
import dtos.request.TicketRequest;
import dtos.response.TicketResponse;
import exceptions.InvalidTicketException;

import java.util.ArrayList;
import java.util.List;

public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;
    private final VehicleRepository vehicleRepository;
    private final OfficerRepository officerRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, VehicleRepository vehicleRepository, OfficerRepository officerRepository) {
        this.ticketRepository = ticketRepository;
        this.vehicleRepository = vehicleRepository;
        this.officerRepository = officerRepository;
    }

    @Override
    public TicketResponse issueTicket(TicketRequest request) {
        validateTicketRequest(request);

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId());
        Officer officer = officerRepository.findById(request.getOfficerId());

        Ticket ticket = new Ticket(0, vehicle, officer, request.getOffense(), request.getDateIssued());
        Ticket savedTicket = ticketRepository.save(ticket);
        return mapToResponse(savedTicket);
    }

    @Override
    public TicketResponse findTicketById(int id) {
        Ticket ticket = ticketRepository.findById(id);
        return mapToResponse(ticket);
    }

    @Override
    public TicketResponse updateTicket(int id, TicketRequest request) {
        validateTicketRequest(request);

        Ticket existingTicket = ticketRepository.findById(id);
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId());
        Officer officer = officerRepository.findById(request.getOfficerId());

        existingTicket.setVehicle(vehicle);
        existingTicket.setIssuedBy(officer);
        existingTicket.setOffense(request.getOffense());
        existingTicket.setDateIssued(request.getDateIssued());

        Ticket updatedTicket = ticketRepository.save(existingTicket);
        return mapToResponse(updatedTicket);
    }

    @Override
    public void deleteTicket(int id) {
        ticketRepository.deleteById(id);
    }

    @Override
    public List<TicketResponse> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        List<TicketResponse> responses = new ArrayList<>();

        for (Ticket ticket : tickets) {
            responses.add(mapToResponse(ticket));
        }

        return responses;
    }

    @Override
    public long getTicketCount() {
        return ticketRepository.count();
    }

    private void validateTicketRequest(TicketRequest request) {
        if (request.getVehicleId() <= 0) {
            throw new InvalidTicketException("Vehicle ID must be greater than 0");
        }
        if (request.getOfficerId() <= 0) {
            throw new InvalidTicketException("Officer ID must be greater than 0");
        }
        if (request.getOffense() == null) {
            throw new InvalidTicketException("Offense cannot be null");
        }
        if (request.getDateIssued() == null) {
            throw new InvalidTicketException("Date issued cannot be null");
        }
    }

    private TicketResponse mapToResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getId(),
                ticket.getVehicle().getPlateNumber(),
                ticket.getIssuedBy().getId(),
                ticket.getIssuedBy().getName(),
                ticket.getOffense(),
                ticket.getDateIssued()
        );
    }
}