package Trafficsystem.dtos.request;

import Trafficsystem.data.models.Gender;
import lombok.Data;

@Data

public class OfficerRequest {
    private String name;
    private String gender;
    private String email;
    private String phoneNumber;
    private String address;
}
