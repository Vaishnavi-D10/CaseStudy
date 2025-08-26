package com.eshopping.UserProfileService.resource;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.eshopping.UserProfileService.pojo.UserProfile;
import com.eshopping.UserProfileService.service.ProfileService;
import com.example.demo.UserProfileDTO;

@RestController
@RequestMapping("/userprofile")
public class ProfileResource {
	
	
	@Autowired
	private ProfileService profileService;
	
	@GetMapping("/test")
    public String testEndpoint() {
        return "User Profile Service is running!";
    }
    
	@PostMapping(value = "/addCustomer",consumes = "application/json")
	public UserProfile addNewCustomerProfile(@RequestBody UserProfile userProfile) {
	    return profileService.addNewCustomerProfile(userProfile);
	}
    
	 @PostMapping("/addMerchant")
	    public void addNewMerchantProfile(@RequestBody UserProfile userProfile) {
	        profileService.addNewMerchantProfile(userProfile);
	    }

	@PostMapping("/addDelivery")
   	public void addNewDeliveryProfile(@RequestBody UserProfile userProfile) {
    profileService.addNewDeliveryProfile(userProfile);
	}
	
	@GetMapping
	public List<UserProfile> getAllProfiles(){
		return profileService.getAllProfiles();
	}
	
	@GetMapping("/{id}")
	public UserProfile getProfile(@PathVariable int id){
		return profileService.getProfile(id);
	}
	
	@PutMapping
    public void updateProfile(@RequestBody UserProfile userProfile) {
        profileService.updateProfile(userProfile);
    }

    @DeleteMapping("/{id}")
    public void deleteProfile(@PathVariable int id) {
        profileService.deleteProfile(id);
    }

    @GetMapping("/mobile/{mobileNumber}")
    public UserProfile findByMobileNo(@PathVariable Long mobileNumber) {
        return profileService.findByMobileNo(mobileNumber);
    }

    @GetMapping("/username/{userName}")
    public UserProfile getByUserName(@PathVariable String userName) {
        return profileService.getByUserName(userName);
    }
    
    @GetMapping("/email/{email}")
    public UserProfileDTO getByEmail(@PathVariable String email) {
        UserProfile user = profileService.getByEmail(email);
        
        UserProfileDTO dto = new UserProfileDTO();
        dto.setEmailId(user.getEmailId());
        dto.setFullName(user.getFullName());
        dto.setRole(user.getRole());
        
        return dto;
    }


    
}
