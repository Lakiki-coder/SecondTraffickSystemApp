package test.repositoriesTest;

import data.Repositories.Tickets;
import data.model.Offence;
import data.model.Ticket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TicketsTest {
    private Tickets ticket ;

    @BeforeEach
    void setUp() {
        ticket = new Tickets();

    }

    @Test
    public void test_ticket_is_saved() {
        Tickets repo = new Tickets();

        Ticket t = new Ticket();
        t.setOffence(Offence.NO_SEAT_BELT);

        Ticket saved = repo.saveTicket(t);

        assertEquals(1, saved.getTicketId());
        assertEquals(1, repo.findAllTickets().size());
    }
    @Test
    public void testNotAvailable() {
        assertEquals(0, ticket.count());
    }
    @Test
    public void testAddTicket() {
        Ticket myticket = new Ticket();
        ticket.saveTicket(myticket);
        assertEquals(1, ticket.count());

    }
    @Test
    public void testFindTicketById() {
        Ticket myticket = new Ticket();
        ticket.saveTicket(myticket);
        assertEquals(1, ticket.count());
        assertEquals(myticket, ticket.findTicketById(String.valueOf(myticket.getTicketId())));

    }
    @Test
    public void testDeleteTicketById() {
        Ticket myticket = new Ticket();
        ticket.saveTicket(myticket);
        ticket.deleteTicketById("1");
        assertEquals(0, ticket.count());
    }

    @Test
    public void testFindAllTicket() {
        Ticket myticket = new Ticket();
        ticket.saveTicket(myticket);
        Ticket mysticket = new Ticket();
        ticket.saveTicket(mysticket);
        ticket.findAllTickets();
        assertEquals(2, ticket.count());

    }
    @Test
    public void  testDeleteAllTicket() {
        Ticket myticket = new Ticket();;
        ticket.saveTicket(myticket);
        Ticket mysticket = new Ticket();;
        ticket.saveTicket(mysticket);
        ticket.deleteAllTickets();
        assertEquals(0, ticket.count());
    }
    @Test
    public void   testDeleteTicket() {
        Ticket myticket = new Ticket();;
        ticket.saveTicket(myticket);
        Ticket mysticket = new Ticket();;
        ticket.saveTicket(mysticket);
        ticket.deleteTicket(myticket);
        ticket.deleteTicket(mysticket);
        assertEquals(0, ticket.count());

    }

}