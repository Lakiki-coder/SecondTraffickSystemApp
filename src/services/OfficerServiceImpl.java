package services;

import data.Repositories.Officers;
import data.Repositories.Vehicles;
import data.model.Officer;
import dtos.request.RegisterOfficerRequest;
import dtos.response.RegisterOfficeResponse;
import utils.MapperForOfficer;

public class OfficerServiceImpl implements OfficerService {
    private Officers officers;


    public OfficerServiceImpl(Officers officers) {
        this.officers = officers;
    }
    @Override
    public RegisterOfficeResponse response(RegisterOfficerRequest request) {

        Officer officer = MapperForOfficer.map(request);
        officers.saveOfficer(officer);
        return null;
    }



}
