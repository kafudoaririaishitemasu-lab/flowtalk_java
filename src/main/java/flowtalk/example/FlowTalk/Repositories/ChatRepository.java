package flowtalk.example.FlowTalk.Repositories;

import flowtalk.example.FlowTalk.Models.Chat;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ChatRepository extends MongoRepository<Chat, String> {

    Chat findByFirstUserIdAndSecondUserId(String firstUserId, String secondUserId);

    Chat findByChatId(String chatId);
}
