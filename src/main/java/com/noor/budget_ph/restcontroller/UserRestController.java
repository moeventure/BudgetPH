package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.dto.responsedto.UserDTO;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.model.LoginRequest;
import com.noor.budget_ph.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(path = "/api/user",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class UserRestController {
    @Autowired
    UserService userService;
    @Autowired
    AuthenticationManager authenticationManager;

    @GetMapping("/getUser")
    public UserDTO getUser(Authentication authentication){
        return userService.getUser(authentication.getName());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()));

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);

        HttpSession session = httpRequest.getSession(true);
        session.setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                context);

        return ResponseEntity.ok("Login successful");
    }

//    @PostMapping("/logout")
//    public ResponseEntity<?> logout(
//            HttpServletRequest request) {
//
//        HttpSession session = request.getSession(false);
//
//        if (session != null) {
//            session.invalidate();
//        }
//
//        SecurityContextHolder.clearContext();
//        return ResponseEntity.ok("Logged out");
//    }

    @PostMapping("/registerUser")
    public ResponseEntity<Response> registerUser(@RequestHeader("invocationFrom") String invocationFrom,
                                                 @Valid @RequestBody User user) throws Exception {
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        userService.registerUser(user);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("User saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isUserCreated", "true")
                .body(response);
    }

    @PostMapping("/changePassword")
    public ResponseEntity<Response> changePassword(@RequestHeader("invocationFrom") String invocationFrom,
                                                 Authentication authentication, @RequestBody String password){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        userService.changePassword(authentication.getName(), password);
        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("User saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isUserCreated", "true")
                .body(response);
    }

}
