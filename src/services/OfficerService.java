package services;

import dtos.request.OfficerRequest;
import dtos.response.OfficerResponse;
import java.util.List;

public interface OfficerService {
    OfficerResponse registerOfficer(OfficerRequest request);

}