//
//package test.Trafficsystem.data.repositories;
//
//import Trafficsystem.data.models.Ticket;
//import Trafficsystem.data.models.offence;
//import Trafficsystem.data.repositories.TicketRepository;
//import Trafficsystem.data.repositories.Tickets;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDateTime;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//class TicketRepositoryTest {
//    private TicketRepository ticketRepository;
//
//    @BeforeEach
//    void setUp() {
//        ticketRepository = new Tickets();
//        ticketRepository.deleteAll();
//    }
//
//    @Test
//    void newRepositoryIsEmptyTest() {
//        assertEquals(0, ticketRepository.count());
//    }
//
//    @Test
//    void saveTicket_countIsOneTest() {
//        assertEquals(0, ticketRepository.count());
//        Ticket ticket = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        ticketRepository.save(ticket);
//        assertEquals(1, ticketRepository.count());
//    }
//
//    @Test
//    void saveTwoTickets_countIsTwoTest() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//        assertEquals(2, ticketRepository.count());
//    }
//
//    @Test
//    void saveTwoTickets_updateSecondTicket_countIsStillTwoTest() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//
//        ticketRepository.save(ticket2);
//
//        assertEquals(2, ticketRepository.count());
//    }
//
//    @Test
//    void saveTwoTickets_findByIdWorksTest() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//
//        assertEquals(ticket2.getId(), ticketRepository.findById(ticket2.getId()).getId());
//    }
//
//    @Test
//    void findByWrongId_throwsExceptionTest() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//        assertThrows(IllegalArgumentException.class, () -> ticketRepository.findById(7));
//    }
//
//    @Test
//    void deleteById_removesTicket() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//
//        ticketRepository.deleteById(ticket1.getId());
//
//        assertThrows(IllegalArgumentException.class, () -> ticketRepository.findById(ticket1.getId()));
//        assertEquals(1, ticketRepository.findAll().size());
//    }
//
//    @Test
//    void deleteAll_worksCorrectly() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//
//        ticketRepository.deleteAll();
//
//        assertThrows(IllegalArgumentException.class, () -> ticketRepository.findById(ticket1.getId()));
//        assertThrows(IllegalArgumentException.class, () -> ticketRepository.findById(ticket2.getId()));
//        assertEquals(0, ticketRepository.count());
//    }
//
//    @Test
//    void delete_removesSpecificTicket() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//
//        ticketRepository.delete(ticket1);
//
//        assertThrows(IllegalArgumentException.class, () -> ticketRepository.findById(ticket1.getId()));
//        assertEquals(ticket2.getId(), ticketRepository.findById(ticket2.getId()).getId());
//        assertEquals(1, ticketRepository.count());
//    }
//
//    @Test
//    void count_returnsCorrectNumber() {
//        Ticket ticket1 = new Ticket(0, null, null, offence.SPEEDING, LocalDateTime.now());
//        Ticket ticket2 = new Ticket(0, null, null, offence.NO_SEATBELT, LocalDateTime.now());
//        ticketRepository.save(ticket1);
//        ticketRepository.save(ticket2);
//        assertEquals(2, ticketRepository.count());
//    }
//}