package Trafficsystem.dtos.response;

import Trafficsystem.data.models.Gender;
import lombok.Data;

@Data
public class OfficerResponse {
    private String id;
    private String name;
    private String gender;
    private String email;

}