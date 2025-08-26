package com.example.demo;

import com.eshopping.UserProfileService.exception.*;
import com.eshopping.UserProfileService.pojo.Address;
import com.eshopping.UserProfileService.pojo.UserProfile;
import com.eshopping.UserProfileService.repository.ProfileRepository;
import com.eshopping.UserProfileService.service.ProfileServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.MockitoAnnotations;

class ProfileServiceImplTest {

    @Mock
    private ProfileRepository profileRepository;

    @InjectMocks
    private ProfileServiceImpl profileService;

    private UserProfile testProfile;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        testProfile = new UserProfile();
        testProfile.setProfileid(1);
        testProfile.setFullName("John Doe");
        testProfile.setMobileNumber(1234567890L);
    }

//    @Test
//    void testAddNewCustomerProfile_Success() {
//        when(profileRepository.findAllByMobileNumber(testProfile.getMobileNumber())).thenReturn(null);
//        when(profileRepository.save(testProfile)).thenReturn(testProfile);
//
//        UserProfile result = profileService.addNewCustomerProfile(testProfile);
//        assertEquals(testProfile.getFullName(), result.getFullName());
//    }

    @Test
    void testAddNewCustomerProfile_ThrowsDuplicateException() {
        when(profileRepository.findAllByMobileNumber(testProfile.getMobileNumber())).thenReturn(testProfile);

        assertThrows(DuplicateMobileNumberException.class,
                () -> profileService.addNewCustomerProfile(testProfile));
    }

    @Test
    void testAddNewCustomerProfile_ThrowsInvalidException() {
        UserProfile invalidProfile = new UserProfile();
        invalidProfile.setMobileNumber(null);

        assertThrows(InvalidUserProfileException.class,
                () -> profileService.addNewCustomerProfile(invalidProfile));
    }

    @Test
    void testAddNewMerchantProfile_Success() {
        assertDoesNotThrow(() -> profileService.addNewMerchantProfile(testProfile));
        verify(profileRepository, times(1)).save(testProfile);
    }

    @Test
    void testGetAllProfiles_ThrowsEmptyListException() {
        when(profileRepository.findAll()).thenReturn(Collections.emptyList());
        assertThrows(EmptyUserProfileListException.class, () -> profileService.getAllProfiles());
    }

    @Test
    void testGetProfile_Success() {
        when(profileRepository.findById(1)).thenReturn(Optional.of(testProfile));
        UserProfile result = profileService.getProfile(1);
        assertEquals(testProfile.getFullName(), result.getFullName());
    }

    @Test
    void testGetProfile_NotFound() {
        when(profileRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(UserProfileNotFoundException.class, () -> profileService.getProfile(1));
    }

    @Test
    void testFindByMobileNo_ReturnsUserProfile() {
        when(profileRepository.findAllByMobileNumber(1234567890L)).thenReturn(testProfile);
        UserProfile result = profileService.findByMobileNo(1234567890L);
        assertNotNull(result);
        assertEquals(testProfile.getFullName(), result.getFullName());
    }
}
