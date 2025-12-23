package utils;

import data.model.Vehicle;
import dtos.request.RegisterVehicleRequestDto;
import dtos.response.RegisterVehicleResponse;

public class MapperForVehicle {


    public static Vehicle ToEntity(RegisterVehicleRequestDto request){

        Vehicle vehicle = new Vehicle();
        vehicle.setName(request.getName());
        vehicle.setModel(request.getModel());
        vehicle.setChassisNumber(String.valueOf(request.getChassisNumber()));
        vehicle.setColour(request.getColour());
        return vehicle;
    }


    public static RegisterVehicleResponse map(Vehicle vehicle){

    RegisterVehicleResponse responseDto = new RegisterVehicleResponse();
    responseDto.setName(vehicle.getName());
    responseDto.setModel(vehicle.getModel());
    responseDto.setChassisNumber(Integer.parseInt(vehicle.getChassisNumber()));
    responseDto.setColour(vehicle.getColour());
    return responseDto;

        }
}
