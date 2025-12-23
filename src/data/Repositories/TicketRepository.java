package data.Repositories;

import data.model.Ticket;

import java.util.List;

public interface TicketRepository {
    Ticket saveTicket(Ticket ticket);
    Ticket findTicketById(String id);
    void updateTicket(Ticket ticket);
    void deleteTicketById(String id);
    void deleteTicket(Ticket ticket);
    void deleteAllTickets();
    List<Ticket> findAllTickets();

}
