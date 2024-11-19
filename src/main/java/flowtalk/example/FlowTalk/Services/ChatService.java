package flowtalk.example.FlowTalk.Services;

import flowtalk.example.FlowTalk.Models.Chat;

public interface ChatService {

    Boolean createChat(String firstUserId, String secondUserId);

    Chat getChatById(String chatId);
}
