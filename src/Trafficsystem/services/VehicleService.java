

package Trafficsystem.services;

import Trafficsystem.dtos.request.VehicleRequest;
import Trafficsystem.dtos.response.VehicleResponse;

public interface VehicleService {
    VehicleResponse registerVehicle(VehicleRequest request);

    VehicleResponse findVehicleById(int id);
//    VehicleResponse findVehicleById(int id);
//    VehicleResponse updateVehicle(int id, VehicleRequest request);
//    void deleteVehicle(int id);
//    List<VehicleResponse> getAllVehicles();
//    long getVehicleCount();
}
