package ng.ridehailingapp.data.repositories;

import ng.ridehailingapp.data.models.Passenger;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PassengerRepository extends MongoRepository<Passenger, String> {
}
