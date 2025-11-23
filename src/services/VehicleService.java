

package services;

import dtos.request.VehicleRequest;
import dtos.response.VehicleResponse;

import java.util.List;

public interface VehicleService {
    VehicleResponse registerVehicle(VehicleRequest request);

    VehicleResponse findVehicleById(int id);
//    VehicleResponse findVehicleById(int id);
//    VehicleResponse updateVehicle(int id, VehicleRequest request);
//    void deleteVehicle(int id);
//    List<VehicleResponse> getAllVehicles();
//    long getVehicleCount();
}
