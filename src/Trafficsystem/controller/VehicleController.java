package Trafficsystem.controller;

import Trafficsystem.dtos.request.VehicleRequest;
import Trafficsystem.dtos.response.VehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import Trafficsystem.services.VehicleService;
@RestController
public class VehicleController {
    @Autowired
    VehicleService vehicleService;


    @PostMapping("/vehicle")
    public VehicleResponse registerVehicle( @RequestBody VehicleRequest request) {
        return vehicleService.registerVehicle(request);
    }

}
