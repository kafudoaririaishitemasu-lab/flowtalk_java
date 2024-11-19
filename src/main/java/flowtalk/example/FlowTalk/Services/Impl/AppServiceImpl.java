package flowtalk.example.FlowTalk.Services.Impl;

import flowtalk.example.FlowTalk.Exception.ApplicationException;
import flowtalk.example.FlowTalk.Models.CreateRequest.LoginRequest;
import flowtalk.example.FlowTalk.Models.CreateRequest.UserCreateRequest;
import flowtalk.example.FlowTalk.Models.User;
import flowtalk.example.FlowTalk.Services.AppService;
import flowtalk.example.FlowTalk.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppServiceImpl implements AppService {
    @Autowired
    private UserService userService;

    @Override
    public Boolean signUp(UserCreateRequest userCreateRequest) {
        if(userService.createUser(userCreateRequest) != null){
            return true;
        }else{
            return false;
        }
    }

    @Override
    public String login(LoginRequest loginRequest) {
        String MOBILE_NUMBER_REGEX = "^[1-9][0-9]{9}$";
        if(loginRequest.getUserNameOrPhone().matches(MOBILE_NUMBER_REGEX)){
            User user = userService.getUserByPhoneNumber(loginRequest.getUserNameOrPhone());
            if(user == null){
                throw new ApplicationException("Phone Number not found");
            }
            if(user.getPassword().equals(loginRequest.getPassword())){
                return user.getUserId();
            }else {
                throw new ApplicationException("Phone number or Password not match");
            }
        }else {
            User user = userService.getUserByUserName(loginRequest.getUserNameOrPhone());
            if(user == null){
                throw new ApplicationException("UserName Not found");
            }
            if(user.getPassword().equals(loginRequest.getPassword())){
                return user.getUserId();
            }else {
                throw new ApplicationException("UserName or Password not match");
            }
        }
    }
}
