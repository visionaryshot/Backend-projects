package Trafficsystem.data.models;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("officer")
@Data
public class Officer {
    private String id;
    private String name;
    private String gender;
    private String email;
}
