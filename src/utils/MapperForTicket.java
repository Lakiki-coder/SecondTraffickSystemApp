package utils;

import data.model.Offence;
import data.model.Officer;
import data.model.Ticket;
import data.model.Vehicle;
import dtos.request.IssueTicketRequest;

public class MapperForTicket {



    public static Ticket ToEntity(IssueTicketRequest request, Vehicle vehicle, Officer officer, Offence offence) {

        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setOfficer(officer);
        ticket.setOffence(offence);
        ticket.setTicketId(request.getTicketId());
        ticket.setOffence(request.getOffence());
        ticket.setHasPaid(request.isHasPaid());
        ticket.setIssueDate(request.getIssueDate());
        return ticket;
    }
}
