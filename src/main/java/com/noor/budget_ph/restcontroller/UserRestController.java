package com.noor.budget_ph.restcontroller;

import com.noor.budget_ph.constants.ApplicationConstants;
import com.noor.budget_ph.dto.responsedto.UserDTO;
import com.noor.budget_ph.model.LoginRequest;
import com.noor.budget_ph.model.LoginResponseDTO;
import com.noor.budget_ph.model.Response;
import com.noor.budget_ph.model.User;
import com.noor.budget_ph.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping(path = "/api/user",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
@RequiredArgsConstructor
public class UserRestController {
    @Autowired
    UserService userService;
    @Autowired
    AuthenticationManager authenticationManager;

    private final Environment env;

    @GetMapping("/getUser")
    public UserDTO getUser(Authentication authentication){
        return userService.getUser(authentication.getName());
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> apiLogin (@RequestBody LoginRequest loginRequest) {
        String jwt = "";
        Authentication authentication = UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.getUsername(),
                loginRequest.getPassword());
        Authentication authenticationResponse = authenticationManager.authenticate(authentication);
        if(null != authenticationResponse && authenticationResponse.isAuthenticated()) {
            if (null != env) {
                String secret = env.getProperty(ApplicationConstants.JWT_SECRET_KEY,
                        ApplicationConstants.JWT_SECRET_DEFAULT_VALUE);
                SecretKey secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
                jwt = Jwts.builder().issuer("BudgetPH").subject("JWT Token")
                        .claim("username", authenticationResponse.getName())
                        .claim("authorities", authenticationResponse.getAuthorities().stream().map(
                                GrantedAuthority::getAuthority).collect(Collectors.joining(",")))
                        .issuedAt(new java.util.Date())
                        .expiration(new java.util.Date((new java.util.Date()).getTime() + 1800000))
                        .signWith(secretKey).compact();
            }
        }
        return ResponseEntity.status(HttpStatus.OK).header(ApplicationConstants.JWT_HEADER,jwt)
                .body(new LoginResponseDTO(HttpStatus.OK.getReasonPhrase(), jwt));
    }

//    Used JWT Token so rendered useless
//    @PostMapping("/logout")
//    public ResponseEntity<?> logout(
//            HttpServletRequest request) {
//
//        HttpSession session = request.getSession(false);
//
//        request.getHeader(ApplicationConstants.JWT_HEADER);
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
