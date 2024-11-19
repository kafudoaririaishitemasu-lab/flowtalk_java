package flowtalk.example.FlowTalk.Controllers;

import flowtalk.example.FlowTalk.Base.ApiResponse;
import flowtalk.example.FlowTalk.Models.Chat;
import flowtalk.example.FlowTalk.Services.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/create")
    public ApiResponse<Boolean> createChat(@RequestParam String firstUserId, String secondUserId){
        return new ApiResponse<>(chatService.createChat(firstUserId, secondUserId), HttpStatus.OK);
    }
    @GetMapping("/by/chatId")
    public ApiResponse<Chat> getChatById(@RequestParam String chatId){
        return new ApiResponse<>(chatService.getChatById(chatId), HttpStatus.OK);
    }
}
