package flowtalk.example.FlowTalk.Repositories;
import flowtalk.example.FlowTalk.Models.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends MongoRepository<Message, String> {

    @Query("{'chatId': ?0}")
    Page<Message> findMessageByChatId(String chatId, PageRequest pageable);
}
