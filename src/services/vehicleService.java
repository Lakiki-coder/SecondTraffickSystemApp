
package services;

import data.model.Vehicle;
import dtos.request.RegisterVehicleRequestDto;
import dtos.response.RegisterVehicleResponse;

public interface vehicleService {
    RegisterVehicleResponse registerVehicle(RegisterVehicleRequestDto requestDto);
}




