package com.eshopping.UserProfileService.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;

import com.eshopping.UserProfileService.pojo.UserProfile;

@EnableJpaRepositories
public interface ProfileRepository extends JpaRepository<UserProfile, Integer> {
	UserProfile findAllByMobileNumber(Long mobileNumber);
	UserProfile findByFullName(String fullName);
	@Query("SELECT u FROM UserProfile u WHERE u.emailId = :emailId")
	Optional<UserProfile> findByEmailId(String emailId);



}
