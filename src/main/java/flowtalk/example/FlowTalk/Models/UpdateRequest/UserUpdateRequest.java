package flowtalk.example.FlowTalk.Models.UpdateRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class UserUpdateRequest {
    private String userId;
    private String name;
    private LocalDate dob;
    private String bio;
    private String email;
}
