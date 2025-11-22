package controller;

import dtos.request.VehicleRequest;
import dtos.response.VehicleResponse;
import services.VehicleService;

public class VehicleController {
}
    private VehicleService vehicleService;

    public VehicleResponse Vehicle(VehicleRequest registerVehicleRequest) {
        return vehicleService.registerVehicle(registerVehicleRequest);
    }
