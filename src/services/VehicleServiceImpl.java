

package services;

import data.models.Owner;
import data.models.Vehicle;
import data.repositories.VehicleRepository;
import dtos.request.VehicleRequest;
import dtos.response.VehicleResponse;
import exceptions.InvalidVehicleException;

import static utils.Mapper.map;
import static utils.Mapper.mapRegisterVehicleResponse;

public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;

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

//    @Override
//    public VehicleResponse findVehicleById(int id) {
//        Vehicle vehicle = vehicleRepository.findById(id);
//        return mapToResponse(vehicle);
//    }
//
//    @Override
//    public VehicleResponse updateVehicle(int id, VehicleRequest request) {
//        validateVehicleRequest(request);
//
//        Vehicle existingVehicle = vehicleRepository.findById(id);
//        existingVehicle.setName(request.getName());
//        existingVehicle.setModel(request.getModel());
//        existingVehicle.setYear(request.getYear());
//        existingVehicle.setColour(request.getColour());
//        existingVehicle.setPlateNumber(request.getPlateNumber());
//        existingVehicle.setChassisNumber(request.getChassisNumber());
//
//        Vehicle updatedVehicle = vehicleRepository.save(existingVehicle);
//        return mapToResponse(updatedVehicle);
//    }
//
//    @Override
//    public void deleteVehicle(int id) {
//        vehicleRepository.deleteById(id);
//    }
//
//    @Override
//    public List<VehicleResponse> getAllVehicles() {
//        List<Vehicle> vehicles = vehicleRepository.findAll();
//        List<VehicleResponse> responses = new ArrayList<>();
//
//        for (Vehicle vehicle : vehicles) {
//            responses.add(mapToResponse(vehicle));
//        }
//
//        return responses;
//    }
//
//    @Override
//    public long getVehicleCount() {
//        return vehicleRepository.count();
//    }
//
    private void validateVehicleRequest(VehicleRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new InvalidVehicleException("Vehicle name cannot be null or empty");
        }
    }


}