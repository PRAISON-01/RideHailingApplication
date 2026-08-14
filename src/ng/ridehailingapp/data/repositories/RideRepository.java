package ng.ridehailingapp.data.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface RideRepository extends MongoRepository<RideRepository, String> {
}
