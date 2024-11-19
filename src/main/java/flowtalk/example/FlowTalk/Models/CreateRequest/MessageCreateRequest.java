package flowtalk.example.FlowTalk.Models.CreateRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
@Getter
@Setter
@AllArgsConstructor
public class MessageCreateRequest {
    private String chatId;
    private String senderId;
    private String receiverId;
    private String content;
    private String sendingTime;
    private LocalDate sendingDate;
}
