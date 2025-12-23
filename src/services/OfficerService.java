package services;

import dtos.request.RegisterOfficerRequest;
import dtos.response.RegisterOfficeResponse;

public interface OfficerService {
    RegisterOfficeResponse response(RegisterOfficerRequest request);


}
