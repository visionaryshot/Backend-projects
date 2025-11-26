//package test.Trafficsystem.data.repositories;
//
//
//import Trafficsystem.data.models.Officer;
//import Trafficsystem.data.repositories.OfficerRepository;
//import Trafficsystem.data.repositories.Officers;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//class OfficerRepositoryTest {
//    private OfficerRepository officerRepository;
//
//    @BeforeEach
//    void setUp() {
//        officerRepository = new Officers();
//        officerRepository.deleteAll();
//    }
//
//    @Test
//    void newRepositoryIsEmptyTest() {
//        assertEquals(0, officerRepository.count());
//    }
//
//    @Test
//    void saveOfficer_countIsOneTest() {
//        assertEquals(0, officerRepository.count());
//        officerRepository.save(new Officer());
//        assertEquals(1, officerRepository.count());
//    }
//
//    @Test
//    void saveTwoOfficers_countIsTwoTest() {
//        officerRepository.save(new Officer());
//        officerRepository.save(new Officer());
//        assertEquals(2, officerRepository.count());
//    }
//
//
//    @Test
//    void saveTwoOfficers_updateSecondOfficer_countIsStillTwoTest() {
//        Officer officer1 = new Officer();
//        Officer officer2 = new Officer();
//
//        officerRepository.save(officer1);
//        officerRepository.save(officer2);
//
//        officerRepository.save(officer2);
//
//        assertEquals(2, officerRepository.count());
//
//    }
//
//    @Test
//    void saveTwoOfficers_findByIdWorksTest() {
//        Officer officer1 = new Officer();
//        Officer officer2 = new Officer();
//
//        officerRepository.save(officer1);
//        officerRepository.save(officer2);
//
//        assertEquals(officer2, officerRepository.findById(officer2.getId()));
//    }
//
//
//    @Test
//    void findByWrongId_throwsExceptionTest() {
//        officerRepository.save(new Officer());
//        officerRepository.save(new Officer());
//        assertThrows(IllegalArgumentException.class, () -> officerRepository.findById(7));
//    }
//
//    @Test
//    void deleteById_removesOfficer() {
//        Officer officer1 = new Officer();
//        Officer officer2 = new Officer();
//
//        officerRepository.save(officer1);
//        officerRepository.save(officer2);
//
//        officerRepository.deleteById(officer1.getId());
//
//        assertThrows(IllegalArgumentException.class, () -> officerRepository.findById(officer1.getId()));
//        assertEquals(1, officerRepository.findAll().size());
//    }
//
//    @Test
//    void deleteAll_worksCorrectly() {
//        Officer officer1 = new Officer();
//        Officer officer2 = new Officer();
//
//        officerRepository.save(officer1);
//        officerRepository.save(officer2);
//
//        officerRepository.deleteAll();
//
//        assertThrows(IllegalArgumentException.class, () -> officerRepository.findById(officer1.getId()));
//        assertThrows(IllegalArgumentException.class, () -> officerRepository.findById(officer2.getId()));
//        assertEquals(0, officerRepository.count());
//    }
//
//    @Test
//    void delete_removesSpecificOfficer() {
//        Officer officer1 = new Officer();
//        Officer officer2 = new Officer();
//
//        officerRepository.save(officer1);
//        officerRepository.save(officer2);
//
//        officerRepository.delete(officer1);
//
//        assertThrows(IllegalArgumentException.class, () -> officerRepository.findById(officer1.getId()));
//        assertEquals(officer2, officerRepository.findById(officer2.getId()));
//        assertEquals(1, officerRepository.count());
//    }
//
//    @Test
//    void count_returnsCorrectNumber() {
//        officerRepository.save(new Officer());
//        officerRepository.save(new Officer());
//        assertEquals(2, officerRepository.count());
//    }
//
//}