package flowtalk.example.FlowTalk.Services.Impl;

import flowtalk.example.FlowTalk.Exception.ApplicationException;
import flowtalk.example.FlowTalk.Models.CreateRequest.MessageCreateRequest;
import flowtalk.example.FlowTalk.Models.Message;
import flowtalk.example.FlowTalk.Repositories.MessageRepository;
import flowtalk.example.FlowTalk.Services.ChatService;
import flowtalk.example.FlowTalk.Services.MessageService;
import flowtalk.example.FlowTalk.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private ChatService chatService;
    @Autowired
    private UserService userService;
    
    @Override
    public Boolean createMessage(MessageCreateRequest messageCreateRequest) {
        if(chatService.getChatById(messageCreateRequest.getChatId()) == null){
            throw new ApplicationException("Chat not found");
        }
        List<String> usersId = List.of(messageCreateRequest.getSenderId(), messageCreateRequest.getReceiverId());
        usersId.forEach(userId -> {
            if(userService.getUserByUserId(userId) == null){
                throw new ApplicationException("User with ID " + userId + " does not exist");
            }
        });
        Message message = getMessage(messageCreateRequest);
        messageRepository.save(message);
        return true;
    }
    private static Message getMessage(MessageCreateRequest messageCreateRequest) {
        Message message = new Message();
        message.setChatId(messageCreateRequest.getChatId());
        message.setSenderId(messageCreateRequest.getSenderId());
        message.setReceiverId(messageCreateRequest.getReceiverId());
        message.setContent(messageCreateRequest.getContent().trim());
        message.setSendingTime(LocalTime.now());
        message.setSendingDate(LocalDate.now());
        message.setHasSeen(false);
        message.setHasDelete(false);
        return message;
    }

    @Override
    public List<Message> getMessageOfChat(String chatId, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("sendingDate"), Sort.Order.desc("sendingTime")));
        Page<Message> messages = messageRepository.findMessageByChatId(chatId, pageable);

        return messages.getContent();
    }
}
