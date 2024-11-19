package flowtalk.example.FlowTalk.Models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "chats")
public class Chat {
    @Id
    private String chatId;
    private String firstUserId;
    private String secondUserId;
}
