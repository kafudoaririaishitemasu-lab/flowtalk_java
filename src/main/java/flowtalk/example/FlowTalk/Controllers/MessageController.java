package flowtalk.example.FlowTalk.Controllers;

import flowtalk.example.FlowTalk.Base.ApiResponse;
import flowtalk.example.FlowTalk.Models.CreateRequest.MessageCreateRequest;
import flowtalk.example.FlowTalk.Models.Message;
import flowtalk.example.FlowTalk.Services.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/message")
@CrossOrigin(origins = "*")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping("/create")
    public ApiResponse<Boolean> createMessage(@RequestBody MessageCreateRequest messageCreateRequest){
        return new ApiResponse<>(messageService.createMessage(messageCreateRequest), HttpStatus.OK);
    }
    @GetMapping("/get")
    public ApiResponse<List<Message>> getMessageOfChat(@RequestParam String chatId, int page, int size){
        return new ApiResponse<>(messageService.getMessageOfChat(chatId,page,size), HttpStatus.OK);
    }
}
