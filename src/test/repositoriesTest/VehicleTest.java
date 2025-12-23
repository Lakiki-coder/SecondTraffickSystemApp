package test.repositoriesTest;

import data.Repositories.VehicleRepository;
import data.Repositories.Vehicles;
import data.model.Vehicle;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {
    private Vehicles vehicle;

    @BeforeEach
    void setUp() {
        vehicle = new Vehicles();

    }

    @Test
    public void test_that_vehicle_is_saved() {
        Vehicles repo = new Vehicles();

        Vehicle vehicle1 = new Vehicle();
        vehicle1.setChassisNumber("123");
        vehicle1.setCount(2);

        Vehicle saved = repo.save(vehicle1);

        assertEquals(1, saved.getCount());
        assertEquals(1, repo.findAll().size());
    }
    @Test
    public void testNotingAvailable() {
        assertEquals(0, vehicle.count());
    }

    @Test
    public void testICanAddVehicle() {
        Vehicle myVehicle = new Vehicle();
        vehicle.save(myVehicle);
        assertEquals(1, vehicle.count());
    }

    @Test
    public void testFindVehicleById() {
        Vehicle myVehicle = new Vehicle();
        vehicle.save(myVehicle);
        assertEquals(1, vehicle.count());
        assertEquals(myVehicle, vehicle.findById(myVehicle.getChassisNumber()));

    }

    @Test
    public void testDeleteVehicleById() {
        Vehicle myVehicle = new Vehicle();
        vehicle.save(myVehicle);
        vehicle.deleteById(1);
        assertEquals(0, vehicle.count());
    }

    @Test
    public void testFindAllVehicles() {
        Vehicle myVehicle = new Vehicle();
        vehicle.save(myVehicle);
        Vehicle mVehicle = new Vehicle();
        vehicle.save(mVehicle);
        assertEquals(2, vehicle.count());

    }

    @Test
    public void testDeleteAllVehicle() {
        Vehicle myVehicle = new Vehicle();
        vehicle.save(myVehicle);
        Vehicle mVehicle = new Vehicle();
        vehicle.save(mVehicle);
        vehicle.deleteAll();
        assertEquals(0, vehicle.count());
    }

    @Test
    public void testDeleteVehicle() {
        Vehicle myVehicle = new Vehicle();
        vehicle.save(myVehicle);
        Vehicle mVehicle = new Vehicle();
        vehicle.save(mVehicle);
        vehicle.delete(myVehicle);
        vehicle.delete(mVehicle);
        assertEquals(0, vehicle.count());

    }
    @Test
    public void testChaiseNumber() {
        Vehicle myVehicle = new Vehicle();
        myVehicle.setChassisNumber(1234);
        assertEquals(1234, myVehicle.getChassisNumber());
    }

    @AfterEach
    public void tearDown() {
        vehicle.deleteAll();
    }




}