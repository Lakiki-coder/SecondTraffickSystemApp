package test.repositoriesTest;

import data.Repositories.Officers;
import data.model.Officer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OfficersTest {
    private Officers officer;

    @BeforeEach
    void setUp() {
        officer = new Officers();

    }
    @Test
    public void test_that_officer_is_saved() {
        Officers repo = new Officers();

        Officer officer1 = new Officer();
        officer1.setOfficerName("Lakiki");
        officer1.setOfficerPhone("100");

        Officer saved = repo.saveOfficer(officer1);

        assertEquals(1, saved.getId());
        assertEquals(1, repo.findAllOfficers().size());
    }
    @Test
    public void testNotAvailable() {
        assertEquals(0, officer.count());
    }

    @Test
    public void testaddOfficer() {
        Officer myOfficer = new Officer();
        officer.saveOfficer(myOfficer);
        assertEquals(1, officer.count());
    }

//    @Test
//    public void testFindOfficerById() {
//        Officer myOfficer = new Officer();
//        officer.saveOfficer(myOfficer);
//        assertEquals(1, officer.count());
//        assertEquals(myOfficer, officer.findOfficerById(myOfficer.getId()));
//
//    }

    @Test
    public void testDeleteOfficerById() {
        Officer myOfficer = new Officer();
        officer.saveOfficer(myOfficer);
        officer.deleteOfficerById("1");
        assertEquals(0, officer.count());
    }

    @Test
    public void testFindAllOfficer() {
        Officer myOfficer = new Officer();
        officer.saveOfficer(myOfficer );
        Officer mysOfficer = new Officer();
        officer.saveOfficer(mysOfficer );
        officer.deleteAllOfficers();
        assertEquals(2, officer.count());

    }
    @Test
    public void  testDeleteAllOfficer() {
        Officer myOfficer = new Officer();
        officer.saveOfficer(myOfficer);
        Officer mysOfficer = new Officer();
        officer.saveOfficer(mysOfficer);
        officer.deleteAllOfficers();
        assertEquals(0, officer.count());
    }
    @Test
    public void   testDeleteOfficer() {
        Officer myOfficer = new Officer();
        officer.saveOfficer(myOfficer);
        Officer mysOfficer = new Officer();;
        officer.saveOfficer( mysOfficer);
        officer.deleteOfficer(myOfficer);
        officer.deleteOfficer( mysOfficer);
        assertEquals(0, officer.count());

    }


}
