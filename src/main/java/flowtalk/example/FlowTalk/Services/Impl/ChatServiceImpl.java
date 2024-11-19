package flowtalk.example.FlowTalk.Services.Impl;

import flowtalk.example.FlowTalk.Exception.ApplicationException;
import flowtalk.example.FlowTalk.Models.Chat;
import flowtalk.example.FlowTalk.Models.User;
import flowtalk.example.FlowTalk.Repositories.ChatRepository;
import flowtalk.example.FlowTalk.Services.ChatService;
import flowtalk.example.FlowTalk.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    private ChatRepository chatRepository;
    @Autowired
    private UserService userService;

    @Override
    public Boolean createChat(String firstUserId, String secondUserId) {
        if (firstUserId.equals(secondUserId)) {
            throw new ApplicationException("Cannot create a chat with the same user");
        }
        List<String> userIds = List.of(firstUserId, secondUserId);
        userIds.forEach(userId -> {
            if (userService.getUserByUserId(userId) == null) {
                throw new ApplicationException("User with ID " + userId + " does not exist");
            }
        });
        if(getChatByFirstAndSecondUserId(firstUserId, secondUserId) != null){
            throw new ApplicationException("Chat already exist");
        }
        Chat chat = new Chat();
        chat.setFirstUserId(firstUserId);
        chat.setSecondUserId(secondUserId);
        chatRepository.save(chat);
        userIds.forEach(userId -> {
            User user = userService.getUserByUserId(userId);
            user.getChats().add(chat);
        });
        return true;
        // todo one side delete chat or not this validation is should be added
    }

    @Override
    public Chat getChatById(String chatId) {
        return chatRepository.findByChatId(chatId);
    }

    private Chat getChatByFirstAndSecondUserId(String firstUserId, String secondUserId){
        return chatRepository.findByFirstUserIdAndSecondUserId(firstUserId, secondUserId);
    }
}
