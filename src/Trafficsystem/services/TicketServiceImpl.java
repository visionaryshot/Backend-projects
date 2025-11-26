package Trafficsystem.services;

import Trafficsystem.data.models.Officer;
import Trafficsystem.data.models.Ticket;
import Trafficsystem.data.models.Vehicle;
import Trafficsystem.data.repositories.OfficerRepository;
import Trafficsystem.data.repositories.TicketRepository;
import Trafficsystem.data.repositories.VehicleRepository;
import Trafficsystem.dtos.request.SettleTicketRequest;
import Trafficsystem.dtos.request.TicketRequest;
import Trafficsystem.dtos.request.ViewTicketRequest;
import Trafficsystem.dtos.response.SettleTicketResponse;
import Trafficsystem.dtos.response.TicketResponse;
import Trafficsystem.dtos.response.ViewTicketResponse;
import Trafficsystem.exceptions.InvalidTicketException;
import Trafficsystem.exceptions.TicketNotFoundException;
import Trafficsystem.exceptions.VehicleNotFoundException;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static Trafficsystem.utils.Mapper.*;
@Service
@AllArgsConstructor
@NoArgsConstructor
public class TicketServiceImpl implements TicketService {
    @Autowired
    private TicketRepository ticketRepository;
    private VehicleRepository vehicleRepository;
    private OfficerRepository officerRepository;

    @Override
    public TicketResponse issueTicket(TicketRequest request) {
        validateTicketRequest(request);

        Optional<Vehicle> vehicle = vehicleRepository.findById(request.getVehicleId());
        if (vehicle == null) {
            throw new VehicleNotFoundException("Vehicle does not exist");
        }

        Optional<Officer> officer = officerRepository.findById(request.getOfficerId());
        if (officer == null) {
            throw new VehicleNotFoundException("Officer does not exist");
        }

        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle.get());
        ticket.setOffense(request.getOffense());
        ticket.setIssuedBy(officer.get());

        Ticket savedTicket = ticketRepository.save(ticket);
        vehicleRepository.save(vehicle.get());
        return mapIssueTicketResponse(savedTicket);
    }

    public ViewTicketResponse viewTickets(ViewTicketRequest request) {
        Optional<Vehicle> vehicle = vehicleRepository.findById(request.getVehicleId());
        if (vehicle == null) {
            throw new VehicleNotFoundException("Vehicle does not exist");
        }

        String foundTickets = vehicle.get().getTickets() + "";

        return mapViewTicketResponse(foundTickets);
    }


    public SettleTicketResponse settleTicket(SettleTicketRequest request) {
        Optional <Vehicle> vehicle = vehicleRepository.findById(String.valueOf(request.getVehicleId()));
        if (vehicle == null) {
            throw new VehicleNotFoundException("Vehicle does not exist");
        }
        Optional<Ticket> ticket = ticketRepository.findById(String.valueOf(request.getTicketId()));
        if (ticket == null) {
            throw new TicketNotFoundException("Ticket does not exist");
        }

        if (ticket.get().getOffense().getOffenceAmount() != request.getAmount()) {
            throw new IllegalArgumentException("Invalid amount to br paid");
        }


        ticket.get().setHasPaid(true);
        ticketRepository.save(ticket.get());
        vehicleRepository.save(vehicle.get());

        return mapSettleTicketResponse(ticket);

    }

    private void validateTicketRequest(TicketRequest request) {
        if (request.getVehicleId().isEmpty()){
            throw new InvalidTicketException("Vehicle ID must be greater than 0");
        }
        if (request.getOfficerId().isEmpty()) {
            throw new InvalidTicketException("Officer ID must be greater than 0");
        }
        if (request.getOffense() == null) {
            throw new InvalidTicketException("Offense cannot be null");
        }
    }
}