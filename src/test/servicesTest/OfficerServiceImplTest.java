package test.servicesTest;

import data.Repositories.Officers;
import data.model.Vehicle;
import dtos.request.RegisterOfficerRequest;
import dtos.response.RegisterOfficeResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.OfficerServiceImpl;

import static org.junit.jupiter.api.Assertions.*;

class OfficerServiceImplTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    public void test_officer_registration_flow() {

        Officers repo = new Officers();
        OfficerServiceImpl service = new OfficerServiceImpl(repo);

        RegisterOfficerRequest request = new RegisterOfficerRequest();
        request.setOfficerName("Officer jiji");
        request.setOfficerPhone("200");

        request.setOfficerAddress("no 333, phase q");

        RegisterOfficeResponse savedVehicle = service.response(request);

        assertNotNull(savedVehicle);
        assertEquals("no 333, phase q", savedVehicle.getAddress());
        assertEquals("200", savedVehicle.getOfficerPhone());
    }

}