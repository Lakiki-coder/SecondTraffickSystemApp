package utils;

import data.model.Officer;
import dtos.request.RegisterOfficerRequest;
import dtos.response.RegisterOfficeResponse;

public class MapperForOfficer {

    public static Officer map(RegisterOfficerRequest request){

        Officer officer = new Officer();


        officer.setOfficerName(request.getOfficerName());
        officer.setOfficerAge(request.getOfficerAge());
        officer.setOfficerAddress(request.getAddress());
        officer.setOfficerEmail(request.getOfficerEmail());
        officer.setOfficerPhone(request.getOfficerPhone());
        return officer;
    }


    public static RegisterOfficeResponse response(Officer officer){

        RegisterOfficeResponse response = new RegisterOfficeResponse();
        response.setOfficerName(officer.getOfficerName());
        response.setOfficerAge(officer.getOfficerAge());
        response.setOfficerAddress(officer.getOfficerAddress());
        response.setOfficerEmail(officer.getOfficerEmail());
        response.setOfficerPhone(officer.getOfficerPhone());
        return response;
    }
}
