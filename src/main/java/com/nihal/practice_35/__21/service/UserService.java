package com.nihal.practice_35.__21.service;

import com.nihal.practice_35.__21.Utility.UserUtility;
import com.nihal.practice_35.__21.annotation.MyCustomAnnotation;
import com.nihal.practice_35.__21.dto.response.UserResponse;
import com.nihal.practice_35.__21.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class UserService {


    @Autowired
    UserUtility userUtility;

    @Autowired
    UserRepository userRepository;

    public void createTable() {
        userRepository.createTable();
    }

    public void insertUser(String userName, int age) {
        userRepository.insertUser(userName, age);
    }

    public List<UserResponse> getUsers() {
        return userRepository.getUsers();
    }

    // @Async("myThreadPoolExecutor") // Necessary when plain java ThreadPoolExecutor used without getAsyncExecutor
    @Async()
    public CompletableFuture<String> asyncMethodTest() {
        System.out.println("inside the asyncMethodTest: " + Thread.currentThread().getName());
        return CompletableFuture.completedFuture("async task result completable Result");
    }

    @Async
    public void updateUser() {
        userUtility.update();
    }

    @MyCustomAnnotation(name = "user")
    public UserResponse getUser() {
        System.out.println("get the user details");
        UserResponse userResponse = new UserResponse();
        userResponse.setName("Nihal");
        userResponse.setUserId(1);
        userResponse.setVerifyStatus("Unverified");
        return userResponse;
    }
}
