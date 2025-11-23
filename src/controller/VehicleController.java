package controller;

import dtos.request.VehicleRequest;
import dtos.response.VehicleResponse;
import services.VehicleService;

public class VehicleController {
    VehicleService vehicleService;

    public VehicleResponse registerVehicle(VehicleRequest request) {
        return vehicleService.registerVehicle(request);
    }

    public VehicleResponse findVehicleById(int id) {
        return vehicleService.findVehicleById(id);
    }


}
