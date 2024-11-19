package flowtalk.example.FlowTalk.Services;

import flowtalk.example.FlowTalk.Models.CreateRequest.MessageCreateRequest;
import flowtalk.example.FlowTalk.Models.Message;

import java.util.List;

public interface MessageService {

    Boolean createMessage(MessageCreateRequest messageCreateRequest);

    List<Message> getMessageOfChat(String chatId, int page, int size);
}
