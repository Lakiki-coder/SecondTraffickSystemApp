package test.servicesTest;

import data.Repositories.VehicleRepository;
import data.Repositories.Vehicles;
import dtos.request.RegisterVehicleRequestDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.VehicleServiceImpl;

import static org.junit.jupiter.api.Assertions.*;

class VehicleServiceImplTest {

    @BeforeEach
    public void setUp() {
    }




        @Test
        public void test_vehicle_registration_flow_without_owner_repo() {

            Vehicles vehicleRepo = new Vehicles();

            VehicleServiceImpl service = new VehicleServiceImpl(vehicleRepo);

            RegisterVehicleRequestDto request = new RegisterVehicleRequestDto();
            request.setChassisNumber(Integer.parseInt("999"));
            request.setModel("NG-5000");
            request.setName("Toyota Corolla");
            request.setModel("2018");


            assertEquals(999, request.getChassisNumber());
            assertEquals(1, request.getId());
        }


}