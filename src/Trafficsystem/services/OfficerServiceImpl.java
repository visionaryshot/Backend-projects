package Trafficsystem.services;

import Trafficsystem.data.models.Officer;
import Trafficsystem.data.repositories.OfficerRepository;
import Trafficsystem.dtos.request.OfficerRequest;
import Trafficsystem.dtos.response.OfficerResponse;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static Trafficsystem.utils.Mapper.map;
import static Trafficsystem.utils.Mapper.mapOfficerResponse;
@Service
@NoArgsConstructor
public class OfficerServiceImpl implements OfficerService{
    @Autowired
    private OfficerRepository officerRepository;
    public OfficerResponse registerOfficer(OfficerRequest request){
        Officer officer = map(request);
        Officer savedOfficer = officerRepository.save(officer);

        return mapOfficerResponse(savedOfficer);
    }
}
