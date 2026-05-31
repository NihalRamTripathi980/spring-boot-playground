package com.nihal.practice_35.__21.repository;

import com.nihal.practice_35.__21.dto.response.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public void createTable(){
        jdbcTemplate.execute("CREATE TABLE users (" +
                "user_id INT AUTO_INCREMENT PRIMARY KEY, "+
                "user_name VARCHAR(100), " +
                "age INT)");
    }
    public void insertUser(String name,int age){
        String insertQuery ="INSERT INTO users (user_name, age) VALUES (?, ?)";
        jdbcTemplate.update(insertQuery,name,age);
    }


    public List<UserResponse> getUsers(){
        String query ="SELECT * from users";
        return jdbcTemplate.query(query,(rs,rowNum) -> {
            UserResponse userResponse = new UserResponse();
            userResponse.setUserId(rs.getInt("user_id"));
            userResponse.setName(rs.getString("user_name"));
            userResponse.setAge(rs.getInt("age"));
            return userResponse;
        });
    }
}
