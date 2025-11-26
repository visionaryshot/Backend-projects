
package Trafficsystem.data.models;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
@Data
@Document("ticket")
public class Ticket {
    @Id
    private String id;
    private Vehicle vehicle;
    private Officer issuedBy;
    private offence offense;
    private LocalDateTime dateIssued = LocalDateTime.now();
    private boolean hasPaid;
}