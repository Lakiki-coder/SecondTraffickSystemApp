package test.servicesTest;

import data.Repositories.Officers;
import data.Repositories.Tickets;
import data.Repositories.Vehicles;
import data.model.Offence;
import data.model.Officer;
import data.model.Vehicle;
import dtos.request.IssueTicketRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.TicketServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class TicketsServiceImplTest {




    @Test
    public void test_issue_ticket_flow() {

        Tickets ticketRepo = new Tickets();
        Vehicles vehicleRepo = new Vehicles();
        Officers officerRepo = new Officers();
        Offence offence = null;

        Vehicle vehicle1 = new Vehicle();
        vehicle1.setChassisNumber("JJJ555");
        vehicle1.setCount(9);
        vehicle1.setName("jeep");
        vehicleRepo.save(vehicle1);

        Officer officer1 = new Officer();
        officer1.setId(1);
        officer1.setOfficerName("Lakiki");
        officerRepo.saveOfficer(officer1);

        TicketServiceImpl service = new TicketServiceImpl(ticketRepo, vehicleRepo, officerRepo,offence);

        IssueTicketRequest req = new IssueTicketRequest();
        req.setVehicleId(1);
        req.setOfficerId("1");
        req.setOffence(offence);


        assertNull(req.getOffence().toString());
        //assertEquals(1,req.);
    }

}