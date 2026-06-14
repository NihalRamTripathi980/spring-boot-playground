package com.nihal.practice_35.__21.controller;

import com.nihal.practice_35.__21.dto.request.UserDetailsRequestDTO;
import com.nihal.practice_35.__21.dto.response.UserDetailsResponseDTO;
import com.nihal.practice_35.__21.dto.response.UserResponse;
import com.nihal.practice_35.__21.exception.CustomException;
import com.nihal.practice_35.__21.exception.ErrorResponse;
import com.nihal.practice_35.__21.service.UserDetailsService;
import com.nihal.practice_35.__21.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping(value = "/api/")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    UserDetailsService userDetailsService;


    @GetMapping("/test-jpa")
    public List<UserDetailsResponseDTO> getUserDetailsList() {
        UserDetailsRequestDTO requestDTO = new UserDetailsRequestDTO();
        requestDTO.setName("Nihal");
        requestDTO.setEmail("nihalramtripathi6@gmail.com");
        userDetailsService.saveUser(requestDTO);
        return userDetailsService.getAllUsers();
    }

    @PostMapping("/addUserDetails")
    public List<UserDetailsResponseDTO> addUserDetails(@RequestBody UserDetailsRequestDTO requestDTO) {
        userDetailsService.saveUser(requestDTO);
        return userDetailsService.getAllUsers();
    }

    @PutMapping("/updateUserDetails/{id}")
    public List<UserDetailsResponseDTO> addUserDetails(@PathVariable Long id, @RequestBody UserDetailsRequestDTO requestDTO) {
        userDetailsService.updateUser(id, requestDTO);
        return userDetailsService.getAllUsers();
    }

    @GetMapping("/getUserDetails/{id}")
    public UserDetailsResponseDTO getAllUsers(@PathVariable Long id) {
        return userDetailsService.getUserDetails(id);
    }


    @PostMapping(path = "/addUser")
    public ResponseEntity<UserResponse> addUser() {
        UserResponse userResponse = userService.getUser();
        Link verifyLink = WebMvcLinkBuilder.linkTo(UserController.class)
                .slash("sms-verify-finish")
                .slash(userResponse.getUserId())
                .withRel("verify")
                .withType("POST");
        userResponse.addLink(verifyLink);
        HttpHeaders headers = new HttpHeaders();
        headers.add("My-Header1", "SomeValue1");
        headers.add("My-Header2", "SomeValue2");
        //    return new ResponseEntity<>(userResponse, HttpStatus.OK);
        return ResponseEntity.status(HttpStatus.OK).headers(headers).body(userResponse);
    }

    @GetMapping(value = "/old-getuser")
    public ResponseEntity<Void> getUserMethod() {
        userService.getUser();
        System.out.println("inside the user thread: " + Thread.currentThread().getName());
        CompletableFuture<String> result = userService.asyncMethodTest();
        String output = null;
        try {
            output = result.get();
            System.out.println(output);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY).header("Location", "/api/getuser").build();
    }

    @GetMapping(value = "/getuser")
    public String getNewUserMethod() {
        userService.getUser();
        System.out.println("inside the user thread: " + Thread.currentThread().getName());
        CompletableFuture<String> result = userService.asyncMethodTest();
        String output = null;
        try {
            output = result.get();
            System.out.println(output);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Success";
    }

    @PostMapping(path = "/updateUser")
    public String updateUser() {
        userService.updateUser();
        return null;
    }

    @GetMapping(value = "/get-user")
    public ResponseEntity<?> getUser() {
        try {
            throw new CustomException(HttpStatus.BAD_GATEWAY, "request is not correct");
        } catch (CustomException e) {
            ErrorResponse errorResponse = new ErrorResponse(new Date(), e.getMessage(), e.getStatus().value());
            return new ResponseEntity<>(errorResponse, e.getStatus());
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse(new Date(), e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/get-user-history")
    public ResponseEntity<?> getUserHistory() {
        throw new IllegalArgumentException("Illegal Arguments found ");

    }

    @GetMapping(value = "/get-users")
    public ResponseEntity<List<UserResponse>> getUserList() {
        //userService.createTable();
        userService.insertUser("nihal_123", 18);
        userService.insertUser("shiva_om", 1);
        List<UserResponse> userResponseList = userService.getUsers();
        return ResponseEntity.status(HttpStatus.OK).body(userResponseList);
    }





    @PostMapping("/addUserOrdersDetails")
    public List<UserDetailsResponseDTO> saveUserOrders(@RequestBody UserDetailsRequestDTO requestDTO) {
        userDetailsService.saveUser(requestDTO);
        return userDetailsService.getAllUsers();
    }


    @DeleteMapping("/user/testOrphan/{id}/{orderId}")
    public void testOrphan(@PathVariable Long id,@PathVariable Long orderId){

        userDetailsService.removeFirstOrder(id,orderId);
    }


   /* @ExceptionHandler(CustomException.class)
    public ResponseEntity<String> handleCustomException(CustomException e) {
        return new ResponseEntity<>(e.getMessage(), e.getStatus());
    }*/

   /* @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleCustomException(Exception e) {
        ErrorResponse errorResponse = new ErrorResponse(new Date(), e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }*/
}
