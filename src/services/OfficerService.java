package services;

import dtos.request.OfficerRequest;
import dtos.response.OfficerResponse;
import java.util.List;

public interface OfficerService {
    OfficerResponse registerOfficer(OfficerRequest request);
    OfficerResponse findOfficerById(int id);
    OfficerResponse updateOfficer(int id, OfficerRequest request);
    void deleteOfficer(int id);
    List<OfficerResponse> getAllOfficers();
    long getOfficerCount();
}