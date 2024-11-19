package flowtalk.example.FlowTalk.Services;

import flowtalk.example.FlowTalk.Models.CreateRequest.LoginRequest;
import flowtalk.example.FlowTalk.Models.CreateRequest.UserCreateRequest;

public interface AppService {

    Boolean signUp(UserCreateRequest userCreateRequest);

    String login(LoginRequest loginRequest);
}
