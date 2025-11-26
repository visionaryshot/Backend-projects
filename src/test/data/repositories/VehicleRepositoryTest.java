//package test.Trafficsystem.data.repositories;
//
//import Trafficsystem.data.models.Vehicle;
//import Trafficsystem.data.repositories.VehicleRepository;
//import Trafficsystem.data.repositories.Vehicles;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//class VehicleRepositoryTest {
//    private VehicleRepository vehicleRepository;
//
//    @BeforeEach
//    void setUp() {
//        vehicleRepository = new Vehicles();
//        vehicleRepository.deleteAll();
//    }
//
//    @Test
//    void newRepositoryIsEmptyTest() {
//        assertEquals(0, vehicleRepository.count());
//    }
//
//    @Test
//    void saveVehicle_countIsOneTest() {
//        assertEquals(0, vehicleRepository.count());
//        vehicleRepository.save(new Vehicle());
//        assertEquals(1, vehicleRepository.count());
//    }
//
//    @Test
//    void saveTwoVehicles_countIsTwoTest() {
//        vehicleRepository.save(new Vehicle());
//        vehicleRepository.save(new Vehicle());
//        assertEquals(2, vehicleRepository.count());
//    }
//
//    @Test
//    void saveTwoVehicles_updateSecondVehicle_countIsStillTwoTest() {
//        Vehicle vehicle1 = new Vehicle();
//        Vehicle vehicle2 = new Vehicle();
//
//        vehicleRepository.save(vehicle1);
//        vehicleRepository.save(vehicle2);
//
//        vehicleRepository.save(vehicle2);
//
//        assertEquals(2, vehicleRepository.count());
//    }
//
//    @Test
//    void saveTwoVehicles_findByIdWorksTest() {
//        Vehicle vehicle1 = new Vehicle();
//        Vehicle vehicle2 = new Vehicle();
//
//        vehicleRepository.save(vehicle1);
//        vehicleRepository.save(vehicle2);
//
//        assertEquals(vehicle2.getId(), vehicleRepository.findById(vehicle2.getId()).getId());
//    }
//
//    @Test
//    void findByWrongId_throwsExceptionTest() {
//        vehicleRepository.save(new Vehicle());
//        vehicleRepository.save(new Vehicle());
//        assertThrows(IllegalArgumentException.class, () -> vehicleRepository.findById(7));
//    }
//
//    @Test
//    void deleteById_removesVehicle() {
//        Vehicle vehicle1 = new Vehicle();
//        Vehicle vehicle2 = new Vehicle();
//
//        vehicleRepository.save(vehicle1);
//        vehicleRepository.save(vehicle2);
//
//        vehicleRepository.deleteById(vehicle1.getId());
//
//        assertThrows(IllegalArgumentException.class, () -> vehicleRepository.findById(vehicle1.getId()));
//        assertEquals(1, vehicleRepository.findAll().size());
//    }
//
//    @Test
//    void deleteAll_worksCorrectly() {
//        Vehicle vehicle1 = new Vehicle();
//        Vehicle vehicle2 = new Vehicle();
//
//        vehicleRepository.save(vehicle1);
//        vehicleRepository.save(vehicle2);
//
//        vehicleRepository.deleteAll();
//
//        assertThrows(IllegalArgumentException.class, () -> vehicleRepository.findById(vehicle1.getId()));
//        assertThrows(IllegalArgumentException.class, () -> vehicleRepository.findById(vehicle2.getId()));
//        assertEquals(0, vehicleRepository.count());
//    }
//
//    @Test
//    void delete_removesSpecificVehicle() {
//        Vehicle vehicle1 = new Vehicle();
//        Vehicle vehicle2 = new Vehicle();
//
//        vehicleRepository.save(vehicle1);
//        vehicleRepository.save(vehicle2);
//
//        vehicleRepository.delete(vehicle1);
//
//        assertThrows(IllegalArgumentException.class, () -> vehicleRepository.findById(vehicle1.getId()));
//        assertEquals(vehicle2.getId(), vehicleRepository.findById(vehicle2.getId()).getId());
//        assertEquals(1, vehicleRepository.count());
//    }
//
//    @Test
//    void count_returnsCorrectNumber() {
//        vehicleRepository.save(new Vehicle());
//        vehicleRepository.save(new Vehicle());
//        assertEquals(2, vehicleRepository.count());
//    }
//}