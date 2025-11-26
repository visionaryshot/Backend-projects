 package Trafficsystem.utils;

import Trafficsystem.data.models.*;
import Trafficsystem.dtos.request.OfficerRequest;
import Trafficsystem.dtos.request.VehicleRequest;
import Trafficsystem.dtos.response.*;

import java.util.Optional;

 public class Mapper {

    public static Vehicle map(VehicleRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setName(request.getName());
        vehicle.setModel(request.getModel());
        vehicle.setYear(request.getYear());
        vehicle.setColour(request.getColour());

        Owner owner = new Owner();
        owner.setName(request.getOwnerName());
        owner.setAddress(request.getOwnerAddress());
        owner.setPhone(request.getOwnerPhone());

        vehicle.setOwner(owner);
        return vehicle;
    }

    public static VehicleResponse mapRegisterVehicleResponse(Vehicle savedVehicle) {
        VehicleResponse vehicleResponse = new VehicleResponse();
        vehicleResponse.setVehicleId(savedVehicle.getId());
        vehicleResponse.setVehicleDetails(savedVehicle.getName() + " " + savedVehicle.getModel());
        vehicleResponse.setOwnerName(savedVehicle.getOwner().getName());

        return vehicleResponse;
    }

    public static Officer map(OfficerRequest request) {
        Officer officer = new Officer();
        officer.setName(request.getName());
        officer.setGender(request.getGender());
        officer.setEmail(request.getEmail());

        return officer;
    }

    public  static OfficerResponse mapOfficerResponse(Officer savedOfficer) {
        OfficerResponse officerResponse = new OfficerResponse();
        officerResponse.setId(savedOfficer.getId());
        officerResponse.setName(savedOfficer.getName());
        officerResponse.setGender(savedOfficer.getGender());
        officerResponse.setEmail(savedOfficer.getEmail());

        return officerResponse;
    }

    public static TicketResponse mapIssueTicketResponse(Ticket savedTicket) {
        TicketResponse ticketResponse = new TicketResponse();
        ticketResponse.setId(savedTicket.getId());
        ticketResponse.setOffense(savedTicket.getOffense());
        ticketResponse.setDateIssued(savedTicket.getDateIssued());
        ticketResponse.setOfficerName(savedTicket.getIssuedBy().getName());

        return ticketResponse;
    }

    public static ViewTicketResponse mapViewTicketResponse(String foundTickets){
        ViewTicketResponse viewTicketResponse = new ViewTicketResponse();
        viewTicketResponse.setTickets(foundTickets);
        return viewTicketResponse;
    }

    public static SettleTicketResponse mapSettleTicketResponse(Optional<Ticket> ticket){
        SettleTicketResponse settleTicketResponse = new SettleTicketResponse();
        settleTicketResponse.setTicketId(ticket.get().getId());
        settleTicketResponse.setOffence(ticket.get().getOffense() + "");
        settleTicketResponse.setHasPaid(ticket.get().isHasPaid()?"yes":"no");
        return settleTicketResponse;
    }

}

