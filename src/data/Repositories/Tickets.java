package data.Repositories;

import data.model.Ticket;
import exceptions.TicketException.TicketExistException;

import java.util.ArrayList;
import java.util.List;

public class Tickets implements TicketRepository {
    private static List<Ticket> tickets  = new ArrayList<>();
    public static int count;

    public Ticket saveTicket(Ticket ticket) {
        if(ticket.getTicketId() == 0) {
            generate();
            ticket.setTicketId(count + 1);

            tickets.add(ticket);
        }
        throw new TicketExistException("Ticket Already exist");
    }

    @Override
    public Ticket findTicketById(String id) {
        for (Ticket ticket : tickets) {
            if (id.equals(ticket.getTicketId())){
                return ticket;
            }
            throw new TicketExistException("Ticket with id" + id + "is not in existence");
        }
        return null;
    }

    public static void generate() {
        count++;
    }

    @Override
    public void updateTicket(Ticket ticket) {
        throw new UnsupportedOperationException("Not supported yet.");

    }

    @Override
    public void deleteTicketById(String id) {
        for (Ticket ticket : tickets) {
            if (id.equals(ticket.getTicketId())) {
                tickets.remove(ticket);
            }
        }

    }

    @Override
    public void deleteTicket(Ticket ticket) {
        if (tickets.contains(ticket)) {
            tickets.remove(ticket);
        }

    }

    @Override
    public void deleteAllTickets() {
        tickets.clear();
    }

    @Override
    public List<Ticket> findAllTickets() {
        return tickets;
    }


    public int count() {
        return tickets.size();
    }
}
