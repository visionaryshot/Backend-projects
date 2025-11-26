//
//
//package test.Trafficsystem.services;
//
//import Trafficsystem.data.models.Gender;
//import Trafficsystem.data.repositories.Officers;
//import Trafficsystem.data.repositories.OfficerRepository;
//import Trafficsystem.dtos.request.OfficerRequest;
//import Trafficsystem.dtos.response.OfficerResponse;
//import Trafficsystem.exceptions.InvalidOfficerException;
//import Trafficsystem.exceptions.OfficerNotFoundException;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import Trafficsystem.services.OfficerService;
//import Trafficsystem.services.OfficerServiceImpl;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class OfficerServiceTest {
//    private OfficerService officerService;
//    private OfficerRepository officerRepository;
//
//    @BeforeEach
//    void setUp() {
//        officerRepository = new Officers();
//        officerService = new OfficerServiceImpl(officerRepository);
//    }
//
//    @Test
//    void registerOfficerAndCreatesNewOfficerTest() {
//        OfficerRequest request = new OfficerRequest("John Doe", Gender.MALE);
//        OfficerResponse response = officerService.registerOfficer(request);
//
//        assertEquals(1, response.getId());
//        assertEquals("John Doe", response.getName());
//        assertEquals(Gender.MALE, response.getGender());
//    }
//
//    @Test
//    void registerTwoOfficersAndCountIsStillTwoTest() {
//        officerService.registerOfficer(new OfficerRequest("John Doe", Gender.MALE));
//        officerService.registerOfficer(new OfficerRequest("Jane Smith", Gender.FEMALE));
//
//        assertEquals(2, officerService.getOfficerCount());
//    }
//
//    @Test
//    void registerOfficerWithNullName_throwsExceptionTest() {
//        OfficerRequest request = new OfficerRequest(null, Gender.MALE);
//        assertThrows(InvalidOfficerException.class, () -> officerService.registerOfficer(request));
//    }
//
//    @Test
//    void registerOfficerWithEmptyNameAndthrowsExceptionTest() {
//        OfficerRequest request = new OfficerRequest("", Gender.MALE);
//        assertThrows(InvalidOfficerException.class, () -> officerService.registerOfficer(request));
//    }
//
//    @Test
//    void registerOfficerWithNullGenderAndthrowsExceptionTest() {
//        OfficerRequest request = new OfficerRequest("John Doe", null);
//        assertThrows(InvalidOfficerException.class, () -> officerService.registerOfficer(request));
//    }
//
//    @Test
//    void findOfficerByIdAndReturnsCorrectOfficerTest() {
//        OfficerRequest request = new OfficerRequest("Jane Smith", Gender.FEMALE);
//        OfficerResponse registered = officerService.registerOfficer(request);
//
//        OfficerResponse found = officerService.findOfficerById(registered.getId());
//
//        assertEquals(registered.getId(), found.getId());
//        assertEquals("Jane Smith", found.getName());
//        assertEquals(Gender.FEMALE, found.getGender());
//    }
//
//    @Test
//    void findOfficerByWrongIdAndThrowsExceptionTest() {
//        assertThrows(OfficerNotFoundException.class, () -> officerService.findOfficerById(999));
//    }
//
//    @Test
//    void updateOfficerAndChangesOfficerDetailsTest() {
//        OfficerRequest registerRequest = new OfficerRequest("John Doe", Gender.MALE);
//        OfficerResponse registered = officerService.registerOfficer(registerRequest);
//
//        OfficerRequest updateRequest = new OfficerRequest("John Updated", Gender.MALE);
//        OfficerResponse updated = officerService.updateOfficer(registered.getId(), updateRequest);
//
//        assertEquals(registered.getId(), updated.getId());
//        assertEquals("John Updated", updated.getName());
//        assertEquals(Gender.MALE, updated.getGender());
//    }
//
//    @Test
//    void updateOfficerWithInvalidIdAndThrowsExceptionTest() {
//        OfficerRequest request = new OfficerRequest("John Doe", Gender.MALE);
//        assertThrows(OfficerNotFoundException.class, () -> officerService.updateOfficer(999, request));
//    }
//
//    @Test
//    void updateOfficerWithInvalidNameAndThrowsExceptionTest() {
//        OfficerResponse registered = officerService.registerOfficer(new OfficerRequest("John Doe", Gender.MALE));
//        OfficerRequest updateRequest = new OfficerRequest("", Gender.MALE);
//
//        assertThrows(InvalidOfficerException.class, () -> officerService.updateOfficer(registered.getId(), updateRequest));
//    }
//
//    @Test
//    void deleteOfficerAndRemovesOfficerTest() {
//        OfficerResponse registered = officerService.registerOfficer(new OfficerRequest("John Doe", Gender.MALE));
//
//        officerService.deleteOfficer(registered.getId());
//
//        assertThrows(OfficerNotFoundException.class, () -> officerService.findOfficerById(registered.getId()));
//        assertEquals(0, officerService.getOfficerCount());
//    }
//
//    @Test
//    void deleteOfficerWithInvalidIdAndThrowsExceptionTest() {
//        assertThrows(OfficerNotFoundException.class, () -> officerService.deleteOfficer(999));
//    }
//
//    @Test
//    void getAllOfficersAndReturnsAllOfficersTest() {
//        officerService.registerOfficer(new OfficerRequest("Officer One", Gender.MALE));
//        officerService.registerOfficer(new OfficerRequest("Officer Two", Gender.FEMALE));
//
//        List<OfficerResponse> officers = officerService.getAllOfficers();
//
//        assertEquals(2, officers.size());
//    }
//
//    @Test
//    void getAllOfficersAndEmptyListWhenNoOfficersTest() {
//        List<OfficerResponse> officers = officerService.getAllOfficers();
//        assertEquals(0, officers.size());
//    }
//
//    @Test
//    void getOfficerCountANdReturnsCorrectCountTest() {
//        assertEquals(0, officerService.getOfficerCount());
//
//        officerService.registerOfficer(new OfficerRequest("Officer One", Gender.MALE));
//        assertEquals(1, officerService.getOfficerCount());
//
//        officerService.registerOfficer(new OfficerRequest("Officer Two", Gender.FEMALE));
//        assertEquals(2, officerService.getOfficerCount());
//    }
//
//    @Test
//    void deleteTwoOfficersAndCountIsZeroTest() {
//        OfficerResponse officer1 = officerService.registerOfficer(new OfficerRequest("Officer One", Gender.MALE));
//        OfficerResponse officer2 = officerService.registerOfficer(new OfficerRequest("Officer Two", Gender.FEMALE));
//
//        officerService.deleteOfficer(officer1.getId());
//        officerService.deleteOfficer(officer2.getId());
//
//        assertEquals(0, officerService.getOfficerCount());
//        assertThrows(OfficerNotFoundException.class, () -> officerService.findOfficerById(officer1.getId()));
//        assertThrows(OfficerNotFoundException.class, () -> officerService.findOfficerById(officer2.getId()));
//    }
//}
