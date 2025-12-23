package services;

import data.Repositories.Vehicles;
import data.model.Vehicle;
import dtos.request.RegisterVehicleRequestDto;
import dtos.response.RegisterVehicleResponse;
import exceptions.VehicleException.VehicleNotInExistence;
import utils.MapperForVehicle;

public class VehicleServiceImpl implements vehicleService {
    private RegisterVehicleRequestDto request;
    private Vehicles vehicles;

    public VehicleServiceImpl( Vehicles vehicles) {}

    @Override
    public RegisterVehicleResponse registerVehicle(RegisterVehicleRequestDto request) {

//        Vehicle vehicle = vehicles.findById(request.getId());
//        if(vehicle == null){
//            throw new VehicleNotInExistence("Vehicle Not In Existence");
//        }

        Vehicle vehicle = MapperForVehicle.ToEntity(request);
        vehicles.save(vehicle);
        return null;


    }
}
