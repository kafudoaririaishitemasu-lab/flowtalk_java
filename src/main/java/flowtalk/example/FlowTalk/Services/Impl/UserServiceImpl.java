package flowtalk.example.FlowTalk.Services.Impl;

import flowtalk.example.FlowTalk.Exception.ApplicationException;
import flowtalk.example.FlowTalk.Models.CreateRequest.UserCreateRequest;
import flowtalk.example.FlowTalk.Models.UpdateRequest.UserUpdateRequest;
import flowtalk.example.FlowTalk.Models.User;
import flowtalk.example.FlowTalk.Repositories.UserRepository;
import flowtalk.example.FlowTalk.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(UserCreateRequest userCreateRequest) {
        String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!userCreateRequest.getEmail().matches(EMAIL_REGEX)) {
            throw new ApplicationException("Wrong E-mail Number");
        }
        if (getUserByUserName(userCreateRequest.getUserName()) != null) {
            throw new ApplicationException("userName already exists");
        }
        if (getUserByEmail(userCreateRequest.getEmail()) != null) {
            throw new ApplicationException("E-mail already exists");
        }
        User user = new User();
        user.setUserName(userCreateRequest.getUserName());
        user.setEmail(userCreateRequest.getEmail());
        user.setPassword(userCreateRequest.getPassword());
        return userRepository.save(user);
    }

    @Cacheable(value = "users", key = "#userId")
    @Override
    public User getUserByUserId(String userId) {
        return userRepository.findByUserId(userId);
    }

    @Override
    public User getUserByUserName(String userName) {
        return userRepository.findByUserName(userName);
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public Boolean updateProfile(UserUpdateRequest userUpdateRequest) {
        User user = getUserByUserId(userUpdateRequest.getUserId());
        if (user == null) {
            throw new ApplicationException("User not found");
        } else {
            user.setName(userUpdateRequest.getName());
            user.setDob(userUpdateRequest.getDob());
            user.setBio(userUpdateRequest.getBio());
            user.setEmail(userUpdateRequest.getEmail());
            userRepository.save(user);
            return true;
        }
    }

    @Override
    public Boolean updateProfilePhoto(String profilePhotoUrl, String userId) {
        User user = getUserByUserId(userId);
        if (user == null) {
            throw new ApplicationException("User Not Found");
        }
        user.setProfilePhoto(profilePhotoUrl);
        userRepository.save(user);
        return true;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
