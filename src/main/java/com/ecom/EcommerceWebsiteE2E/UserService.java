package com.ecom.EcommerceWebsiteE2E;

import model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private List<User> userList = new ArrayList<>();

    public List<User> fetchAllUsers(){
        return userList;
    }

    public List<User> addUser(User user){
        userList.add(user);
        return userList;
    }

    // instead of using loop we can use stream from Java

    public Optional<User> getUserById(long id){
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public User updateExistingUser(User user){
        Optional<User> userToUpdate = userList.stream()
                .filter(userStream -> user.getId().equals(userStream.getId()))
                .findFirst();
        // use of map for the optional object value and call the value or else throw exception
        return userToUpdate
                .map(userObject -> updateUserDetails(userObject, user))
                .orElse(null);
    }

    private User updateUserDetails(User user, User reqUpdateUser){

        // constructor and method reference ::
      Optional.ofNullable(reqUpdateUser.getFirstName()).ifPresent(user :: setFirstName);
      Optional.ofNullable(reqUpdateUser.getLastName()).ifPresent(user::setLastName);
      return user;
    }


}
