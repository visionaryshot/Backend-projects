package services;

import data.models.Officer;
import data.models.Ticket;
import data.models.Vehicle;
import data.models.offence;
import data.repositories.OfficerRepository;
import data.repositories.TicketRepository;
import data.repositories.VehicleRepository;
import dtos.request.SettleTicketRequest;
import dtos.request.TicketRequest;
import dtos.request.ViewTicketRequest;
import dtos.response.SettleTicketResponse;
import dtos.response.TicketResponse;
import dtos.response.ViewTicketResponse;
import exceptions.InvalidTicketException;
import exceptions.TicketNotFoundException;
import exceptions.VehicleNotFoundException;

import java.time.LocalDateTime;
import java.util.List;

import static utils.Mapper.*;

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
        if(vehicle == null){
            throw new VehicleNotFoundException("Vehicle does not exist");
        }

        Officer officer = officerRepository.findById(request.getOfficerId());
        if(officer == null){
            throw new VehicleNotFoundException("Officer does not exist");
        }

        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setOffense(request.getOffense());
        ticket.setIssuedBy(officer);

        Ticket savedTicket = ticketRepository.save(ticket);
        vehicleRepository.save(vehicle);
        return mapIssueTicketResponse(savedTicket);
    }

    public ViewTicketResponse viewTickets(ViewTicketRequest request){
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId());
        if (vehicle == null){
            throw new VehicleNotFoundException("Vehicle does not exist");
        }

        String foundTickets = vehicle.getTickets() + "";

        return mapViewTicketResponse(foundTickets);
    }



    public SettleTicketResponse settleTicket (SettleTicketRequest request) {
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId());
        if (vehicle == null) {
            throw new VehicleNotFoundException("Vehicle does not exist");
        }
        Ticket ticket = ticketRepository.findById(request.getTicketId());
        if (ticket == null) {
            throw new TicketNotFoundException("Ticket does not exist");
        }

        if (ticket.getOffense().getOffenceAmount() != request.getAmount()) {
            throw new IllegalArgumentException("Invalid amount to br paid");
        }

//        for(Ticket ticketIn: vehicle.getTickets()){
//            if(ticketIn.getId() == ticket.getId()){
//                ticketIn.setHasPaid(true);
//                ticketRepository.save(ticketIn);
//                break;
//            }
//        }

        ticket.setHasPaid(true);
        ticketRepository.save(ticket);
        vehicleRepository.save(vehicle);

        return mapSettleTicketResponse(ticket);




    }






































//    @Override
//    public TicketResponse findTicketById(int id) {
//        Ticket ticket = ticketRepository.findById(id);
//        return mapToResponse(ticket);
//    }

//    @Override
//    public TicketResponse updateTicket(int id, TicketRequest request) {
//        validateTicketRequest(request);
//
//        Ticket existingTicket = ticketRepository.findById(id);
//        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId());
//        Officer officer = officerRepository.findById(request.getOfficerId());
//
//        existingTicket.setVehicle(vehicle);
//        existingTicket.setIssuedBy(officer);
//        existingTicket.setOffense(request.getOffense());
//        existingTicket.setDateIssued(request.getDateIssued());
//
//        Ticket updatedTicket = ticketRepository.save(existingTicket);
//        return mapToResponse(updatedTicket);
//    }
//
//    @Override
//    public void deleteTicket(int id) {
//        ticketRepository.deleteById(id);
//    }

//    @Override
//    public List<TicketResponse> getAllTickets() {
//        List<Ticket> tickets = ticketRepository.findAll();
//        List<TicketResponse> responses = new ArrayList<>();
//
//        for (Ticket ticket : tickets) {
//            responses.add(mapToResponse(ticket));
//        }
//
//        return responses;
//    }

//    @Override
//    public long getTicketCount() {
//        return ticketRepository.count();
//    }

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

    }

//    private TicketResponse mapToResponse(Ticket ticket) {
//        return new TicketResponse(
//                ticket.getId(),
//                ticket.getVehicle().getId(),
//                ticket.getVehicle().getPlateNumber(),
//                ticket.getIssuedBy().getId(),
//                ticket.getIssuedBy().getName(),
//                ticket.getOffense(),
//                ticket.getDateIssued()
//        );
//    }
}