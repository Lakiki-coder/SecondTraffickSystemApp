package data.Repositories;

import data.model.Vehicle;

import java.util.List;

public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);
    Vehicle update(Vehicle vehicle);
    List<Vehicle> findAll();
    Vehicle findById(int id);
    void deleteById(int id);
    void delete(Vehicle vehicle);
    void deleteAll();
    int count();
    Vehicle findByChassisNumber(String chassisNumber);
}
