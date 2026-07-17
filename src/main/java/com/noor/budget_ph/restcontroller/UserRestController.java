package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(path = "/api/user",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class UserRestController {
    @Autowired
    UserRepository userRepository;

    @GetMapping("/getUser")
    public User getUserByUsername(@RequestParam(name = "username")  String name){
        return userRepository.findByUsername(name);
    }

    @PostMapping("/registerUser")
    public ResponseEntity<Response> registerUser(@RequestHeader("invocationFrom") String invocationFrom,
                                                 @Valid @RequestBody User user){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        userRepository.save(user);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Message saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isUserCreated", "true")
                .body(response);
    }
}
