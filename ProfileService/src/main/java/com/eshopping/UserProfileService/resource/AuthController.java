package com.eshopping.UserProfileService.resource;

//AuthController.java
import com.eshopping.UserProfileService.dto.AuthRequest;
import com.eshopping.UserProfileService.dto.AuthResponse;
import com.eshopping.UserProfileService.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

 @Autowired
 private AuthenticationManager authManager;

 @Autowired
 private JwtUtil jwtUtil;

 @Autowired
 private UserDetailsService userDetailsService;

 @PostMapping("/login")
 public ResponseEntity<?> login(@RequestBody AuthRequest request) {
     try {
         UsernamePasswordAuthenticationToken authToken =
                 new UsernamePasswordAuthenticationToken(request.getEmailId(), request.getPassword());

         authManager.authenticate(authToken);

         UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmailId());
         String token = jwtUtil.generateToken(userDetails.getUsername());

         return ResponseEntity.ok(new AuthResponse(token));
     } catch (BadCredentialsException e) {
         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
     } catch (Exception e) {
         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Authentication failed");
     }
 }

}
