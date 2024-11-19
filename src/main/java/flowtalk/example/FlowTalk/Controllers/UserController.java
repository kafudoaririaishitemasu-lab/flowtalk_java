package flowtalk.example.FlowTalk.Controllers;

import flowtalk.example.FlowTalk.Base.ApiResponse;
import flowtalk.example.FlowTalk.Models.UpdateRequest.UserUpdateRequest;
import flowtalk.example.FlowTalk.Models.User;
import flowtalk.example.FlowTalk.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/by/Id")
    public ApiResponse<User> getUserById(@RequestParam String userId){
        return new ApiResponse<>(userService.getUserByUserId(userId), HttpStatus.OK);
    }

    @PutMapping("/update/profile/photo")
    public ApiResponse<Boolean> updateProfilePhoto(@RequestParam String profilePhotoUrl, String userId) {
        return new ApiResponse<>(userService.updateProfilePhoto(profilePhotoUrl, userId), HttpStatus.OK);
    }

    @PutMapping("/update/profile")
    public ApiResponse<Boolean> updateProfile(@RequestBody UserUpdateRequest userUpdateRequest) {
        return new ApiResponse<>(userService.updateProfile(userUpdateRequest), HttpStatus.OK);
    }

    @GetMapping("/list")
    public ApiResponse<List<User>> getAllUsers() {
        return new ApiResponse<>(userService.getAllUsers(), HttpStatus.OK);
    }

    // for UserName and number verification
    @GetMapping("/by/userName")
    public boolean getUserByUserName(@RequestParam String userName) {
        return userService.getUserByUserName(userName) == null;
    }

    @GetMapping("/by/phoneNumber")
    public boolean getUserByPhoneNumber(@RequestParam String phoneNumber) {
        return userService.getUserByPhoneNumber(phoneNumber) == null;
    }

}
