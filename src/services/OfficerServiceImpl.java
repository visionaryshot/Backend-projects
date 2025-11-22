package services;

import data.models.Officer;
import data.repositories.OfficerRepository;
import dtos.request.OfficerRequest;
import dtos.response.OfficerResponse;
import exceptions.InvalidOfficerException;
import exceptions.OfficerNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class OfficerServiceImpl implements OfficerService {
    private final OfficerRepository officerRepository;

    public OfficerServiceImpl(OfficerRepository officerRepository) {
        this.officerRepository = officerRepository;
    }

    @Override
    public OfficerResponse registerOfficer(OfficerRequest request) {
        validateOfficerRequest(request);

        Officer officer = new Officer();
        officer.setName(request.getName());
        officer.setGender(request.getGender());

        Officer savedOfficer = officerRepository.save(officer);
        return mapToResponse(savedOfficer);
    }

    @Override
    public OfficerResponse findOfficerById(int id) {
        try {
            Officer officer = officerRepository.findById(id);
            return mapToResponse(officer);
        } catch (IllegalArgumentException e) {
            throw new OfficerNotFoundException("Officer with id " + id + " not found");
        }
    }

    @Override
    public OfficerResponse updateOfficer(int id, OfficerRequest request) {
        validateOfficerRequest(request);

        try {
            Officer existingOfficer = officerRepository.findById(id);
            existingOfficer.setName(request.getName());
            existingOfficer.setGender(request.getGender());

            Officer updatedOfficer = officerRepository.save(existingOfficer);
            return mapToResponse(updatedOfficer);
        } catch (IllegalArgumentException e) {
            throw new OfficerNotFoundException("Officer with id " + id + " not found");
        }
    }

    @Override
    public void deleteOfficer(int id) {
        try {
            officerRepository.deleteById(id);
        } catch (IllegalArgumentException e) {
            throw new OfficerNotFoundException("Officer with id " + id + " not found");
        }
    }

    @Override
    public List<OfficerResponse> getAllOfficers() {
        List<Officer> officers = officerRepository.findAll();
        List<OfficerResponse> responses = new ArrayList<>();

        for (Officer officer : officers) {
            responses.add(mapToResponse(officer));
        }

        return responses;
    }

    @Override
    public long getOfficerCount() {
        return officerRepository.count();
    }

    private void validateOfficerRequest(OfficerRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new InvalidOfficerException("Officer name cannot be null or empty");
        }
        if (request.getGender() == null) {
            throw new InvalidOfficerException("Officer gender cannot be null");
        }
    }

    private OfficerResponse mapToResponse(Officer officer) {
        return new OfficerResponse(officer.getId(), officer.getName(), officer.getGender());
    }
}