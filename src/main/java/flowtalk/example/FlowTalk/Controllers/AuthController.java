package flowtalk.example.FlowTalk.Controllers;

import flowtalk.example.FlowTalk.Authentication.JwtUtil;
import flowtalk.example.FlowTalk.Base.ApiResponse;
import flowtalk.example.FlowTalk.Models.CreateRequest.LoginRequest;
import flowtalk.example.FlowTalk.Models.Response.AuthResponse;
import flowtalk.example.FlowTalk.Services.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private AppService appService;

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        String userId = appService.login(loginRequest);
        if (userId != null) {
            String token = jwtUtil.generateToken(userId);
            System.out.println(token);
            return new ApiResponse<>(new AuthResponse(token), HttpStatus.OK);
        } else {
            return new ApiResponse<>(HttpStatus.BAD_REQUEST);
        }
    }
}



