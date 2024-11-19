package flowtalk.example.FlowTalk.Services;

import flowtalk.example.FlowTalk.Models.CreateRequest.UserCreateRequest;
import flowtalk.example.FlowTalk.Models.UpdateRequest.UserUpdateRequest;
import flowtalk.example.FlowTalk.Models.User;

import java.util.List;

public interface UserService {

    User createUser(UserCreateRequest userCreateRequest);

    User getUserByUserId(String userId);

    User getUserByUserName(String userName);

    User getUserByPhoneNumber(String phoneNumber);

    Boolean updateProfile(UserUpdateRequest userUpdateRequest);

    Boolean updateProfilePhoto(String profilePhotoUrl, String userId);

    List<User> getAllUsers();
}
