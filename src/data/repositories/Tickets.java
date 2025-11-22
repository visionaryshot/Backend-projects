package data.repositories;

import data.models.Ticket;
import exceptions.TicketNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class Tickets implements TicketRepository {
    private List<Ticket> tickets;
    private int nextId;

    public Tickets() {
        this.tickets = new ArrayList<>();
        this.nextId = 1;
    }

    @Override
    public Ticket save(Ticket ticket) {
        if (ticket.getId() > 0) {
            for (int count = 0; count < tickets.size(); count++) {
                if (tickets.get(count).getId() == ticket.getId()) {
                    tickets.set(count, ticket);
                    return ticket;
                }
            }
        }

        ticket.setId(nextId);
        nextId++;
        tickets.add(ticket);
        return ticket;
    }

    @Override
    public Ticket findById(int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getId() == id) {
                return ticket;
            }
        }
        throw new TicketNotFoundException("Ticket with id " + id + " not found");
    }

    @Override
    public List<Ticket> findAll() {
        return new ArrayList<>(tickets);
    }

    @Override
    public void deleteById(int id) {
        for (int count = 0; count < tickets.size(); count++) {
            if (tickets.get(count).getId() == id) {
                tickets.remove(count);
                return;
            }
        }
        throw new TicketNotFoundException("Ticket with id " + id + " not found");
    }

    @Override
    public void deleteAll() {
        tickets.clear();
        nextId = 1;
    }

    @Override
    public void delete(Ticket ticket) {
        for (int count = 0; count < tickets.size(); count++) {
            if (tickets.get(count).getId() == ticket.getId()) {
                tickets.remove(count);
                return;
            }
        }
        throw new TicketNotFoundException("Ticket not found");
    }

    @Override
    public long count() {
        return tickets.size();
    }
}


//
//package data.repositories;
//
//import data.models.Ticket;
//import java.util.ArrayList;
//import java.util.List;
//
//public class Tickets implements TicketRepository {
//    private List<Ticket> tickets;
//    private int nextId;
//
//    public Tickets() {
//        this.tickets = new ArrayList<>();
//        this.nextId = 1;
//    }
//
//    @Override
//    public Ticket save(Ticket ticket) {
//        if (ticket.getId() > 0) {
//            for (int count = 0; count < tickets.size(); count++) {
//                if (tickets.get(count).getId() == ticket.getId()) {
//                    tickets.set(count, ticket);
//                    return ticket;
//                }
//            }
//        }
//
//        ticket.setId(nextId);
//        nextId++;
//        tickets.add(ticket);
//        return ticket;
//    }
//
//    @Override
//    public Ticket findById(int id) {
//        for (Ticket ticket : tickets) {
//            if (ticket.getId() == id) {
//                return ticket;
//            }
//        }
//        throw new IllegalArgumentException("Ticket with id " + id + " not found");
//    }
//
//    @Override
//    public List<Ticket> findAll() {
//        return new ArrayList<>(tickets);
//    }
//
//    @Override
//    public void deleteById(int id) {
//        for (int count = 0; count < tickets.size(); count++) {
//            if (tickets.get(count).getId() == id) {
//                tickets.remove(count);
//                return;
//            }
//        }
//        throw new IllegalArgumentException("Ticket with id " + id + " not found");
//    }
//
//    @Override
//    public void deleteAll() {
//        tickets.clear();
//        nextId = 1;
//    }
//
//    @Override
//    public void delete(Ticket ticket) {
//        for (int count = 0; count < tickets.size(); count++) {
//            if (tickets.get(count).getId() == ticket.getId()) {
//                tickets.remove(count);
//                return;
//            }
//        }
//        throw new IllegalArgumentException("Ticket not found");
//    }
//
//    @Override
//    public long count() {
//        return tickets.size();
//    }
//}