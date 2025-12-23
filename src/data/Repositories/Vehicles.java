package data.Repositories;

import data.model.Vehicle;
import exceptions.VehicleException.VehicleNotInExistence;

import java.util.ArrayList;
import java.util.List;

public class Vehicles implements VehicleRepository{

    private static List<Vehicle> vehicles =  new ArrayList<>();
    private static int count;


    @Override
    public Vehicle save(Vehicle vehicle) {

        for (Vehicle veh : vehicles) {
            if (veh.getChassisNumber() == vehicle.getChassisNumber()) {
                throw new RuntimeException("Vehicle already exists");
            }
        }
            vehicles.add(vehicle);

        return vehicle;
    }

    @Override
    public Vehicle update(Vehicle vehicle) {
        if(vehicle.getChassisNumber().equals(0) ){
            count++;
            vehicle.setChassisNumber(String.valueOf(count));
            vehicles.add(vehicle);
        }else {
            if(vehicle.getChassisNumber().equals(0)){
                return vehicle;
            }
        }
        return null;
    }

    @Override
    public List<Vehicle> findAll() {
        return List.of();
    }




    @Override
    public Vehicle findById(int id) {
        for(Vehicle veh : vehicles){
            if(veh.getChassisNumber().equals(0) || veh.getChassisNumber().equals(id)){
                return veh;
            }else {
                throw new VehicleNotInExistence("Vehicle does not exist");
            }
        }
        return null;
    }

    @Override
    public void deleteById(int id) {
        vehicles.remove(findById(id));
    }

    @Override
    public void delete(Vehicle vehicle) {
        for(Vehicle veh : vehicles){
            if(veh.getChassisNumber() == vehicle.getChassisNumber()){
                vehicles.remove(veh);
            }
        }
    }

    @Override
    public void deleteAll() {
        vehicles.clear();

    }

    @Override
    public int count() {
        return vehicles.size();
    }

    @Override
    public Vehicle findByChassisNumber(String chassisNumber) {
        for(Vehicle veh : vehicles){
            if(veh.getChassisNumber().equals(chassisNumber)){
                return veh;
            }
            throw new VehicleNotInExistence("Vehicle does not exist");
        }

        return null;
    }
}
