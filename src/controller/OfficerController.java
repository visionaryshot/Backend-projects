package controller;


import data.models.Officer;
import dtos.request.OfficerRequest;
import dtos.response.OfficerResponse;
import services.OfficerService;

public class OfficerController {

    private OfficerService officerService;

    public OfficerResponse officerResponse(OfficerRequest officerRequest) {
        return officerService.registerOfficer(officerRequest);
    }


}