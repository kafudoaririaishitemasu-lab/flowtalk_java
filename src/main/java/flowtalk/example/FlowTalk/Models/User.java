package flowtalk.example.FlowTalk.Models;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Document(collection = "users")
public class User {
    @Id
    private String userId;
    private String profilePhoto;
    private String userName;
    private String name;
    private LocalDate dob;
    private String bio;
    private String password;
    private String phoneNumber;
    private String email;
    private List<Chat> chats;

    public User(){
        this.chats = new ArrayList<>();
    }
}