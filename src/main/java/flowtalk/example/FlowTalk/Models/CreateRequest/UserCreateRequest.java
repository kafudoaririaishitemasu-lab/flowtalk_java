package flowtalk.example.FlowTalk.Models.CreateRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserCreateRequest {
    private String userName;
    private String phoneNumber;
    private String password;
}
