
package Trafficsystem.data.repositories;

import Trafficsystem.data.models.Vehicle;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository  extends MongoRepository <Vehicle,String> {
    Optional<Vehicle> findById(String id);

}
