package data.repositories;

import data.models.Vehicle;
import exceptions.VehicleNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class Vehicles implements VehicleRepository {
    private List<Vehicle> vehicles;
    private int nextId;

    public Vehicles() {
        this.vehicles = new ArrayList<>();
        this.nextId = 1;
    }

    @Override
    public Vehicle save(Vehicle vehicle) {
        if (vehicle.getId() > 0) {
            for (int count = 0; count < vehicles.size(); count++) {
                if (vehicles.get(count).getId() == vehicle.getId()) {
                    vehicles.set(count, vehicle);
                    return vehicle;
                }
            }
        }

        vehicle.setId(nextId);
        nextId++;
        vehicles.add(vehicle);
        return vehicle;
    }

    @Override
    public Vehicle findById(int id) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getId() == id) {
                return vehicle;
            }
        }
        throw new VehicleNotFoundException("Vehicle with id " + id + " not found");
    }

    @Override
    public List<Vehicle> findAll() {
        return new ArrayList<>(vehicles);
    }

    @Override
    public void deleteById(int id) {
        for (int count = 0; count < vehicles.size(); count++) {
            if (vehicles.get(count).getId() == id) {
                vehicles.remove(count);
                return;
            }
        }
        throw new VehicleNotFoundException("Vehicle with id " + id + " not found");
    }

    @Override
    public void deleteAll() {
        vehicles.clear();
        nextId = 1;
    }

    @Override
    public void delete(Vehicle vehicle) {
        for (int count = 0; count < vehicles.size(); count++) {
            if (vehicles.get(count).getId() == vehicle.getId()) {
                vehicles.remove(count);
                return;
            }
        }
        throw new VehicleNotFoundException("Vehicle not found");
    }

    @Override
    public long count() {
        return vehicles.size();
    }
}