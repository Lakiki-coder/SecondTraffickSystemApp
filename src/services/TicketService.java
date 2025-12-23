package services;

import data.model.Ticket;
import dtos.request.IssueTicketRequest;
import dtos.response.IssueTicketResponse;
import dtos.response.RegisterVehicleResponse;

public interface TicketService {
    IssueTicketResponse issueTicket(IssueTicketRequest request );
}
