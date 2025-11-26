

package Trafficsystem.services;

import Trafficsystem.data.models.Vehicle;
import Trafficsystem.data.repositories.VehicleRepository;
import Trafficsystem.dtos.request.VehicleRequest;
import Trafficsystem.dtos.response.VehicleResponse;
import Trafficsystem.exceptions.InvalidVehicleException;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static Trafficsystem.utils.Mapper.map;
import static Trafficsystem.utils.Mapper.mapRegisterVehicleResponse;

@Service
@NoArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    @Autowired
    private  VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public VehicleResponse registerVehicle(VehicleRequest request) {
        validateVehicleRequest(request);

        Vehicle vehicle = map(request);
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return mapRegisterVehicleResponse(savedVehicle);


    }

    @Override
    public VehicleResponse findVehicleById(int id) {
        return null;
    }


    private void validateVehicleRequest(VehicleRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new InvalidVehicleException("Vehicle name cannot be null or empty");
        }
    }


}