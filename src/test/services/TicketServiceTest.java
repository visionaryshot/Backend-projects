
package test.services;

import data.models.Gender;
import data.models.Offense;
import data.repositories.*;
import dtos.request.OfficerRequest;
import dtos.request.TicketRequest;
import dtos.request.VehicleRequest;
import dtos.response.OfficerResponse;
import dtos.response.TicketResponse;
import dtos.response.VehicleResponse;
import exceptions.InvalidTicketException;
import exceptions.OfficerNotFoundException;
import exceptions.TicketNotFoundException;
import exceptions.VehicleNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.*;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TicketServiceTest {
    private TicketService ticketService;
    private VehicleService vehicleService;
    private OfficerService officerService;
    private TicketRepository ticketRepository;
    private VehicleRepository vehicleRepository;
    private OfficerRepository officerRepository;

    @BeforeEach
    void setUp() {
        ticketRepository = new Tickets();
        vehicleRepository = new Vehicles();
        officerRepository = new Officers();

        ticketService = new TicketServiceImpl(ticketRepository, vehicleRepository, officerRepository);
        vehicleService = new VehicleServiceImpl(vehicleRepository);
        officerService = new OfficerServiceImpl(officerRepository);
    }

    @Test
    void issueTicketAndCreatesNewTicketTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));

        TicketRequest request = new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now());
        TicketResponse response = ticketService.issueTicket(request);

        assertEquals(1, response.getId());
        assertEquals(vehicle.getId(), response.getVehicleId());
        assertEquals("ABC-1234", response.getVehiclePlateNumber());
        assertEquals(officer.getId(), response.getOfficerId());
        assertEquals("Officer John", response.getOfficerName());
        assertEquals(Offense.SPEEDING, response.getOffense());
    }

    @Test
    void issueTwoTicketsAndCountIsStillTwoTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));

        ticketService.issueTicket(new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now()));
        ticketService.issueTicket(new TicketRequest(vehicle.getId(), officer.getId(), Offense.NO_SEATBELT, LocalDateTime.now()));

        assertEquals(2, ticketService.getTicketCount());
    }

    @Test
    void issueTicketWithInvalidVehicleIdAndThrowsExceptionTest() {
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));
        TicketRequest request = new TicketRequest(999, officer.getId(), Offense.SPEEDING, LocalDateTime.now());

        assertThrows(VehicleNotFoundException.class, () -> ticketService.issueTicket(request));
    }



    @Test
    void issueTicketWithZeroVehicleIdAndThrowsExceptionTest() {
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));
        TicketRequest request = new TicketRequest(0, officer.getId(), Offense.SPEEDING, LocalDateTime.now());

        assertThrows(InvalidTicketException.class, () -> ticketService.issueTicket(request));
    }

    @Test
    void issueTicketWithNullOffenseAndThrowsExceptionTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));
        TicketRequest request = new TicketRequest(vehicle.getId(), officer.getId(), null, LocalDateTime.now());

        assertThrows(InvalidTicketException.class, () -> ticketService.issueTicket(request));
    }

    @Test
    void findTicketByIdAndReturnsCorrectTicketTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));
        TicketRequest request = new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now());
        TicketResponse issued = ticketService.issueTicket(request);

        TicketResponse found = ticketService.findTicketById(issued.getId());

        assertEquals(issued.getId(), found.getId());
        assertEquals(Offense.SPEEDING, found.getOffense());
    }

    @Test
    void findTicketByWrongIdAndThrowsExceptionTest() {
        assertThrows(TicketNotFoundException.class, () -> ticketService.findTicketById(999));
    }

    @Test
    void updateTicketAndChangesTicketDetailsTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));
        TicketRequest issueRequest = new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now());
        TicketResponse issued = ticketService.issueTicket(issueRequest);

        TicketRequest updateRequest = new TicketRequest(vehicle.getId(), officer.getId(), Offense.DRINK_DRIVING, LocalDateTime.now());
        TicketResponse updated = ticketService.updateTicket(issued.getId(), updateRequest);

        assertEquals(issued.getId(), updated.getId());
        assertEquals(Offense.DRINK_DRIVING, updated.getOffense());
    }

    @Test
    void updateTicketWithInvalidIdAndThrowsExceptionTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));
        TicketRequest request = new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now());

        assertThrows(TicketNotFoundException.class, () -> ticketService.updateTicket(999, request));
    }

    @Test
    void deleteTicketAndRemovesTicketTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));
        TicketResponse issued = ticketService.issueTicket(new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now()));

        ticketService.deleteTicket(issued.getId());

        assertThrows(TicketNotFoundException.class, () -> ticketService.findTicketById(issued.getId()));
        assertEquals(0, ticketService.getTicketCount());
    }

    @Test
    void deleteTicketWithInvalidIdAndThrowsExceptionTest() {
        assertThrows(TicketNotFoundException.class, () -> ticketService.deleteTicket(999));
    }

    @Test
    void getAllTicketsAndReturnsAllTicketsTest() {
        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));

        ticketService.issueTicket(new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now()));
        ticketService.issueTicket(new TicketRequest(vehicle.getId(), officer.getId(), Offense.NO_SEATBELT, LocalDateTime.now()));

        List<TicketResponse> tickets = ticketService.getAllTickets();

        assertEquals(2, tickets.size());
    }

    @Test
    void getAllTicketsAndEmptyListWhenNoTicketsTest() {
        List<TicketResponse> tickets = ticketService.getAllTickets();
        assertEquals(0, tickets.size());
    }

    @Test
    void getTicketCountAndReturnsCorrectCountTest() {
        assertEquals(0, ticketService.getTicketCount());

        VehicleResponse vehicle = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
        OfficerResponse officer = officerService.registerOfficer(new OfficerRequest("Officer John", Gender.MALE));

        ticketService.issueTicket(new TicketRequest(vehicle.getId(), officer.getId(), Offense.SPEEDING, LocalDateTime.now()));
        assertEquals(1, ticketService.getTicketCount());

        ticketService.issueTicket(new TicketRequest(vehicle.getId(), officer.getId(), Offense.NO_SEATBELT, LocalDateTime.now()));
        assertEquals(2, ticketService.getTicketCount());
    }
}
