package services;

import data.models.Officer;
import data.repositories.OfficerRepository;
import dtos.request.OfficerRequest;
import dtos.response.OfficerResponse;

import static utils.Mapper.map;
import static utils.Mapper.mapOfficerResponse;

public class OfficerServiceImpl {
    private OfficerRepository officerRepository;
    public OfficerResponse registerOfficer(OfficerRequest request){
        Officer officer = map(request);
        Officer savedOfficer = officerRepository.save(officer);

        return mapOfficerResponse(savedOfficer);
    }
}
