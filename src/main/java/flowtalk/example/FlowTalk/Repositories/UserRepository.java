package flowtalk.example.FlowTalk.Repositories;

import flowtalk.example.FlowTalk.Models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    User findByUserId(String userId);

    User findByUserName(String userName);

    User findByPhoneNumber(String phoneNumber);
}
