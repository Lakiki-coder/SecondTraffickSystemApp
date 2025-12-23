package data.Repositories;

import data.model.Officer;

import exceptions.OfficerException.OfficerExistException;

import java.util.ArrayList;
import java.util.List;

import static data.Repositories.Tickets.generate;

public class Officers implements OfficersRepository{
    private List<Officer> officers =  new ArrayList<>();
    public static int count;

    @Override
    public Officer saveOfficer(Officer officer) {
        if(officer.getId() == 0) {
            generate();
            officer.setId(count + 1);

            officers.add(officer);
        }
        throw new OfficerExistException("Officer Already exist");
    }

    @Override
    public Officer findOfficerById(String id) {
        for (Officer officer : officers) {
            if (id.equals(officer.getId())){
                return officer;
            }
            throw new OfficerExistException("officer with id" + id + "is not in existence");
        }
        return null;
    }

    @Override
    public void deleteOfficerById(String id) {
        for (Officer officer : officers) {
            if (id.equals(officer.getId())) {
                officers.remove(officer);
            }
        }
    }

    @Override
    public void deleteOfficer(Officer officer) {
        officers.remove(officer);

    }

    @Override
    public void deleteAllOfficers() {
        officers.clear();

    }

    @Override
    public List<Officer> findAllOfficers() {
        return officers;
    }

    public int count() {
        return officers.size();
    }
}
