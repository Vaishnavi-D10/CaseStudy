// CustomUserDetailsService.java
package com.eshopping.UserProfileService.security;

import com.eshopping.UserProfileService.pojo.UserProfile;
import com.eshopping.UserProfileService.repository.ProfileRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private ProfileRepository profileRepository;

//    @Override
//    public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException {
//        // Using orElseThrow to unwrap the Optional<UserProfile> and throw an exception if not present
//        UserProfile user = profileRepository.findByEmailId(emailId)
//            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//        return new org.springframework.security.core.userdetails.User(
//            user.getEmailId(),
//            user.getPassword(), // must already be encoded
//            List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().toUpperCase()))
//        );
//    }
    
    @Override
    public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException {
        Optional<UserProfile> user = profileRepository.findByEmailId(emailId);

        // 👇 Print the user Optional to check if it's present
        System.out.println("User from DB: " + user);

        if (user.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + emailId);
        }

        UserProfile userProfile = user.get();

        // return a Spring Security User or your custom UserDetails
        return new org.springframework.security.core.userdetails.User(
                userProfile.getEmailId(),
                userProfile.getPassword(),
                new ArrayList<>()
        );
    }


}
