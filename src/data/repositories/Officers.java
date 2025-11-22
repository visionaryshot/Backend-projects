package data.repositories;

import data.models.Officer;
import java.util.ArrayList;
import java.util.List;

public class Officers implements OfficerRepository {
    private List<Officer> officers;
    private int nextId;

    public Officers() {
        this.officers = new ArrayList<>();
        this.nextId = 1;
    }

    @Override
    public Officer save(Officer officer) {
        if (officer.getId() > 0) {
            for (int count = 0; count < officers.size(); count++) {
                if (officers.get(count).getId() == officer.getId()) {
                    officers.set(count, officer);
                    return officer;
                }
            }
        }


        officer.setId(nextId);
        nextId++;
        officers.add(officer);
        return officer;
    }

    @Override
    public Officer findById(int id) {
        for (Officer officer : officers) {
            if (officer.getId() == id) {
                return officer;
            }
        }
        throw new IllegalArgumentException("Officer with id " + id + " not found");
    }

    @Override
    public List<Officer> findAll() {
        return new ArrayList<>(officers);
    }

    @Override
    public void deleteById(int id) {
        for (int count = 0; count < officers.size(); count++) {
            if (officers.get(count).getId() == id) {
                officers.remove(count);
                return;
            }
        }
        throw new IllegalArgumentException("Officer with id " + id + " not found");
    }

    @Override
    public void deleteAll() {
        officers.clear();
        nextId = 1;
    }

    @Override
    public void delete(Officer officer) {
        for (int count = 0; count < officers.size(); count++) {
            if (officers.get(count).getId() == officer.getId()) {
                officers.remove(count);
                return;
            }
        }
        throw new IllegalArgumentException("Officer not found");
    }

    @Override
    public long count() {
        return officers.size();
    }
}