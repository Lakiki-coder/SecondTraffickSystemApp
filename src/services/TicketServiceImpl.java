package services;


import data.Repositories.Officers;
import data.Repositories.Tickets;
import data.Repositories.Vehicles;
import data.model.Offence;
import data.model.Officer;
import data.model.Ticket;
import data.model.Vehicle;
import dtos.request.IssueTicketRequest;
import dtos.response.IssueTicketResponse;
import exceptions.OfficerException.OfficerExistException;
import exceptions.VehicleException.VehicleNotInExistence;
import utils.MapperForOfficer;
import utils.MapperForTicket;

import java.time.LocalDateTime;

public class TicketServiceImpl implements TicketService {

    private Tickets tickets;
    private Vehicles vehicles;
    private Officers officers;
    private Offence offence;

    public TicketServiceImpl(Tickets tickets, Vehicles vehicles, Officers officers, Offence offence) {
        this.tickets = tickets;
        this.vehicles = vehicles;
        this.officers = officers;
    }
    @Override
    public IssueTicketResponse issueTicket(IssueTicketRequest request) {

        Vehicle vehicle = vehicles.findById(request.getVehicleId());
        if(vehicle == null){
            throw new VehicleNotInExistence("Vehicle with id " + request.getVehicleId() + " not found");
        }
        Officer officer = officers.findOfficerById(request.getOfficerId());
        if(officer == null){
            throw new OfficerExistException("Officer with id " + request.getOfficerId() + " not found");
        }

        Ticket ticket = MapperForTicket.ToEntity(request,vehicle,officer,offence);
        tickets.saveTicket(ticket);

        return null;
    }

}
