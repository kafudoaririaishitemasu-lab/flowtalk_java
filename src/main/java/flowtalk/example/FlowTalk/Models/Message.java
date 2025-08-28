package flowtalk.example.FlowTalk.Models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalTime;


@Getter
@Setter
@NoArgsConstructor
@Document(collection = "message")
public class Message {
    @Id
    private String messageId;
    private String content;
    private boolean hasSeen;
    private boolean hasDelete;
    private String senderId;
    private String receiverId;
    private String chatId;
    private LocalTime sendingTime;
    private LocalDate sendingDate;
}
