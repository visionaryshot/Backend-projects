//
//package test.Trafficsystem.services;
//
//import Trafficsystem.data.repositories.VehicleRepository;
//import Trafficsystem.data.repositories.Vehicles;
//import Trafficsystem.dtos.request.VehicleRequest;
//import Trafficsystem.dtos.response.VehicleResponse;
//import Trafficsystem.exceptions.InvalidVehicleException;
//import Trafficsystem.exceptions.VehicleNotFoundException;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import Trafficsystem.services.VehicleService;
//import Trafficsystem.services.VehicleServiceImpl;
//
//import java.time.Year;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class VehicleServiceTest {
//    private VehicleService vehicleService;
//    private VehicleRepository vehicleRepository;
//
//    @BeforeEach
//    void setUp() {
//        vehicleRepository = new Vehicles();
//        vehicleService = new VehicleServiceImpl(vehicleRepository);
//    }
//
//    @Test
//    void registerVehicleAndCreatesNewVehicleTest() {
//        VehicleRequest request = new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345");
//        VehicleResponse response = vehicleService.registerVehicle(request);
//
//        assertEquals(1, response.getId());
//        assertEquals("Toyota", response.getName());
//        assertEquals("Camry", response.getModel());
//        assertEquals(Year.of(2020), response.getYear());
//        assertEquals("Blue", response.getColour());
//        assertEquals("ABC-1234", response.getPlateNumber());
//        assertEquals("CH12345", response.getChassisNumber());
//    }
//
//    @Test
//    void registerTwoVehiclesAndCountIsStillTwoTest() {
//        vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
//        vehicleService.registerVehicle(new VehicleRequest("Honda", "Accord", Year.of(2021), "Red", "XYZ-5678", "CH67890"));
//
//        assertEquals(2, vehicleService.getVehicleCount());
//    }
//
//    @Test
//    void registerVehicleWithNullName_throwsExceptionTest() {
//        VehicleRequest request = new VehicleRequest(null, "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345");
//        assertThrows(InvalidVehicleException.class, () -> vehicleService.registerVehicle(request));
//    }
//
//    @Test
//    void registerVehicleWithEmptyNameAndthrowsExceptionTest() {
//        VehicleRequest request = new VehicleRequest("", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345");
//        assertThrows(InvalidVehicleException.class, () -> vehicleService.registerVehicle(request));
//    }
//
//    @Test
//    void registerVehicleWithNullPlateNumberAndthrowsExceptionTest() {
//        VehicleRequest request = new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", null, "CH12345");
//        assertThrows(InvalidVehicleException.class, () -> vehicleService.registerVehicle(request));
//    }
//
//    @Test
//    void findVehicleByIdAndReturnsCorrectVehicleTest() {
//        VehicleRequest request = new VehicleRequest("Honda", "Accord", Year.of(2021), "Red", "XYZ-5678", "CH67890");
//        VehicleResponse registered = vehicleService.registerVehicle(request);
//
//        VehicleResponse found = vehicleService.findVehicleById(registered.getId());
//
//        assertEquals(registered.getId(), found.getId());
//        assertEquals("Honda", found.getName());
//        assertEquals("Accord", found.getModel());
//        assertEquals("XYZ-5678", found.getPlateNumber());
//    }
//
//    @Test
//    void findVehicleByWrongIdAndThrowsExceptionTest() {
//        assertThrows(VehicleNotFoundException.class, () -> vehicleService.findVehicleById(999));
//    }
//
//    @Test
//    void updateVehicleAndChangesVehicleDetailsTest() {
//        VehicleRequest registerRequest = new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345");
//        VehicleResponse registered = vehicleService.registerVehicle(registerRequest);
//
//        VehicleRequest updateRequest = new VehicleRequest("Toyota Updated", "Camry V6", Year.of(2021), "Red", "ABC-1234", "CH12345");
//        VehicleResponse updated = vehicleService.updateVehicle(registered.getId(), updateRequest);
//
//        assertEquals(registered.getId(), updated.getId());
//        assertEquals("Toyota Updated", updated.getName());
//        assertEquals("Camry V6", updated.getModel());
//        assertEquals(Year.of(2021), updated.getYear());
//        assertEquals("Red", updated.getColour());
//    }
//
//    @Test
//    void updateVehicleWithInvalidIdAndThrowsExceptionTest() {
//        VehicleRequest request = new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345");
//        assertThrows(VehicleNotFoundException.class, () -> vehicleService.updateVehicle(999, request));
//    }
//
//    @Test
//    void updateVehicleWithInvalidNameAndThrowsExceptionTest() {
//        VehicleResponse registered = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
//        VehicleRequest updateRequest = new VehicleRequest("", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345");
//
//        assertThrows(InvalidVehicleException.class, () -> vehicleService.updateVehicle(registered.getId(), updateRequest));
//    }
//
//    @Test
//    void deleteVehicleAndRemovesVehicleTest() {
//        VehicleResponse registered = vehicleService.registerVehicle(new VehicleRequest("Toyota", "Camry", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
//
//        vehicleService.deleteVehicle(registered.getId());
//
//        assertThrows(VehicleNotFoundException.class, () -> vehicleService.findVehicleById(registered.getId()));
//        assertEquals(0, vehicleService.getVehicleCount());
//    }
//
//    @Test
//    void deleteVehicleWithInvalidIdAndThrowsExceptionTest() {
//        assertThrows(VehicleNotFoundException.class, () -> vehicleService.deleteVehicle(999));
//    }
//
//    @Test
//    void getAllVehiclesAndReturnsAllVehiclesTest() {
//        vehicleService.registerVehicle(new VehicleRequest("Vehicle One", "Model1", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
//        vehicleService.registerVehicle(new VehicleRequest("Vehicle Two", "Model2", Year.of(2021), "Red", "XYZ-5678", "CH67890"));
//
//        List<VehicleResponse> vehicles = vehicleService.getAllVehicles();
//
//        assertEquals(2, vehicles.size());
//    }
//
//    @Test
//    void getAllVehiclesAndEmptyListWhenNoVehiclesTest() {
//        List<VehicleResponse> vehicles = vehicleService.getAllVehicles();
//        assertEquals(0, vehicles.size());
//    }
//
//    @Test
//    void getVehicleCountANdReturnsCorrectCountTest() {
//        assertEquals(0, vehicleService.getVehicleCount());
//
//        vehicleService.registerVehicle(new VehicleRequest("Vehicle One", "Model1", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
//        assertEquals(1, vehicleService.getVehicleCount());
//
//        vehicleService.registerVehicle(new VehicleRequest("Vehicle Two", "Model2", Year.of(2021), "Red", "XYZ-5678", "CH67890"));
//        assertEquals(2, vehicleService.getVehicleCount());
//    }
//
//    @Test
//    void deleteTwoVehiclesAndCountIsZeroTest() {
//        VehicleResponse vehicle1 = vehicleService.registerVehicle(new VehicleRequest("Vehicle One", "Model1", Year.of(2020), "Blue", "ABC-1234", "CH12345"));
//        VehicleResponse vehicle2 = vehicleService.registerVehicle(new VehicleRequest("Vehicle Two", "Model2", Year.of(2021), "Red", "XYZ-5678", "CH67890"));
//
//        vehicleService.deleteVehicle(vehicle1.getId());
//        vehicleService.deleteVehicle(vehicle2.getId());
//
//        assertEquals(0, vehicleService.getVehicleCount());
//        assertThrows(VehicleNotFoundException.class, () -> vehicleService.findVehicleById(vehicle1.getId()));
//        assertThrows(VehicleNotFoundException.class, () -> vehicleService.findVehicleById(vehicle2.getId()));
//    }
//}