package flowtalk.example.FlowTalk.Controllers;

import flowtalk.example.FlowTalk.Base.ApiResponse;
import flowtalk.example.FlowTalk.Models.CreateRequest.LoginRequest;
import flowtalk.example.FlowTalk.Models.CreateRequest.UserCreateRequest;
import flowtalk.example.FlowTalk.Services.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*")
public class AppController {

    @Autowired
    private AppService appService;

    @PostMapping("/signup")
    public ApiResponse<Boolean> signUp(@RequestBody UserCreateRequest userCreateRequest){
        return new ApiResponse<>(appService.signUp(userCreateRequest), HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ApiResponse<String> login(@RequestBody LoginRequest loginRequest){
        return new ApiResponse<>(appService.login(loginRequest),HttpStatus.OK);
    }

}
