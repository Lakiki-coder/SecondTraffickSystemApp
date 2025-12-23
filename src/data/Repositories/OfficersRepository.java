package data.Repositories;

import data.model.Officer;

import java.util.List;

public interface OfficersRepository {
    Officer saveOfficer(Officer officer);
    Officer findOfficerById(String id);
    void deleteOfficerById(String id);
    void deleteOfficer(Officer officer);
    void deleteAllOfficers();
    List<Officer> findAllOfficers();


}
