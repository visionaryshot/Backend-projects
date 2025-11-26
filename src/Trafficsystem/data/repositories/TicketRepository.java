
package Trafficsystem.data.repositories;

import Trafficsystem.data.models.Ticket;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface TicketRepository  extends MongoRepository<Ticket,String> {

}

