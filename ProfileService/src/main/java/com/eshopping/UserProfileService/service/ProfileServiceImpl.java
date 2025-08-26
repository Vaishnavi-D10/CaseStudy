package com.eshopping.UserProfileService.service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.eshopping.UserProfileService.pojo.Address;
import com.eshopping.UserProfileService.pojo.UserProfile;
import com.eshopping.UserProfileService.repository.ProfileRepository;
import com.eshopping.UserProfileService.exception.*;

@Service
public class ProfileServiceImpl implements ProfileService {
    private static final Logger logger = LoggerFactory.getLogger(ProfileServiceImpl.class);
    
    @Autowired
    private ProfileRepository profileRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    
    @Override
    public UserProfile addNewCustomerProfile(UserProfile userProfile) {
        if (userProfile.getMobileNumber() == null || userProfile.getFullName() == null) {
            throw new InvalidUserProfileException("Full name and mobile number are required.");
        }

        UserProfile existing = profileRepository.findAllByMobileNumber(userProfile.getMobileNumber());
        if (existing != null) {
            throw new DuplicateMobileNumberException("Mobile number already in use.");
        }
        
        // 🔐 Encode the password before saving
        userProfile.setPassword(passwordEncoder.encode(userProfile.getPassword()));

        if (userProfile.getAddresses() != null) {
            for (Address address : userProfile.getAddresses()) {
                address.setUserProfile(userProfile);
            }
        }
        return profileRepository.save(userProfile);
    }

    
    @Override
    public void addNewMerchantProfile(UserProfile userProfile) {
        try {
            logger.info("Saving merchant profile: {}", userProfile);

            // 🔥 Set userProfile for each address
            if (userProfile.getAddresses() != null) {
                for (Address address : userProfile.getAddresses()) {
                    address.setUserProfile(userProfile);
                }
            }

            profileRepository.save(userProfile);
            logger.info("Merchant profile saved successfully");
        } catch (Exception e) {
            logger.error("Error saving merchant profile", e);
            throw new RuntimeException("Failed to save merchant profile", e);
        }
    }

    
    @Override
    public void addNewDeliveryProfile(UserProfile userProfile) {
        try {
            logger.info("Saving delivery profile: {}", userProfile);

            // 🔥 Set userProfile for each address
            if (userProfile.getAddresses() != null) {
                for (Address address : userProfile.getAddresses()) {
                    address.setUserProfile(userProfile);
                }
            }

            profileRepository.save(userProfile);
            logger.info("Delivery profile saved successfully");
        } catch (Exception e) {
            logger.error("Error saving delivery profile", e);
            throw new RuntimeException("Failed to save delivery profile", e);
        }
    }

    
    // Other methods remain the same
    @Override
    public List<UserProfile> getAllProfiles() {
        List<UserProfile> profiles = profileRepository.findAll();
        if (profiles.isEmpty()) {
            throw new EmptyUserProfileListException("No user profiles available.");
        }
        return profiles;
    }
    
    @Override
    public UserProfile getProfile(int id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> new UserProfileNotFoundException("User profile with ID " + id + " not found"));
    }    
    @Override
    public void updateProfile(UserProfile userProfile) {
        profileRepository.save(userProfile);
    }
    
    @Override
    public void deleteProfile(int id) {
        profileRepository.deleteById(id);
    }
    
    @Override
    public UserProfile findByMobileNo(Long mobileNumber) {
        return profileRepository.findAllByMobileNumber(mobileNumber);
    }
    
    @Override
    public UserProfile getByUserName(String userName) {
        return profileRepository.findByFullName(userName);
    }
    
    @Override
    public UserProfile getByEmail(String emailId) {
        // Unwrap the Optional and throw an exception if the user is not found
        return profileRepository.findByEmailId(emailId)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + emailId));
    }

}