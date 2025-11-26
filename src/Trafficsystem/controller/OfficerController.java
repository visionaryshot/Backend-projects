package Trafficsystem.controller;
import Trafficsystem.dtos.request.OfficerRequest;
import Trafficsystem.dtos.response.OfficerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import Trafficsystem.services.OfficerService;

@RestController
public class OfficerController {
    @Autowired
    private OfficerService officerService;

@PostMapping("/officer")
    public OfficerResponse officerResponse( @RequestBody OfficerRequest request) {
        return officerService.registerOfficer(request);
    }


}