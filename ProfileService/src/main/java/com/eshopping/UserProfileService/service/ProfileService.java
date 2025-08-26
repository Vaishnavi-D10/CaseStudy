package com.eshopping.UserProfileService.service;

import java.util.List;

import com.eshopping.UserProfileService.pojo.UserProfile;

public interface ProfileService {
	UserProfile addNewCustomerProfile(UserProfile userProfile);
	void addNewMerchantProfile(UserProfile userProfile);
	void addNewDeliveryProfile(UserProfile userProfile);
    List<UserProfile> getAllProfiles();
    UserProfile getProfile(int id);
    void updateProfile(UserProfile userProfile);
    void deleteProfile(int id);
    UserProfile findByMobileNo(Long mobileNumber);
    UserProfile getByUserName(String userName);
    UserProfile getByEmail(String email);


}
