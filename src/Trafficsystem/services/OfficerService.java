package Trafficsystem.services;

import Trafficsystem.dtos.request.OfficerRequest;
import Trafficsystem.dtos.response.OfficerResponse;

public interface OfficerService {
    OfficerResponse registerOfficer(OfficerRequest request);

}