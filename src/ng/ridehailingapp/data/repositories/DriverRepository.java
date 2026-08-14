package ng.ridehailingapp.data.repositories;

import ng.ridehailingapp.data.models.Driver;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DriverRepository extends MongoRepository<Driver, String> {
}
