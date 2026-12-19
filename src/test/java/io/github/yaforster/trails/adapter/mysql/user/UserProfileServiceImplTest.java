package io.github.yaforster.trails.adapter.mysql.user;

import io.github.yaforster.trails.core.PagedResult;

import io.github.yaforster.trails.app.services.UserProfileService.UserPage;
import io.github.yaforster.trails.app.services.UserProfileService.UserProfilePictureChange;
import io.github.yaforster.trails.app.services.UserProfileService.UserProfileChange;
import io.github.yaforster.trails.core.data.TrailsScreenshotFileBuilder;
import io.github.yaforster.trails.core.data.TrailsScreenshotFile;
import io.github.yaforster.trails.core.user.UserProfile;
import io.github.yaforster.trails.core.user.UserProfilePicture;
import io.github.yaforster.trails.core.user.UserProfilePictureResource;
import io.github.yaforster.trails.core.user.UserProfileUpdate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.ImageIO;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserProfileServiceImplTest {

    private final UserProfileRepository repository = mock(UserProfileRepository.class);
    private final UserProfileServiceImpl service = new UserProfileServiceImpl(repository);

    @Test
    @DisplayName("Get Or Create Profile should Create ID Only Profile when Missing")
    void getOrCreateProfile_shouldCreateIdOnlyProfile_whenMissing() {
        UUID userId = UUID.randomUUID();
        when(repository.findById(userId)).thenReturn(Optional.empty());
        when(repository.save(any(UserProfileEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserProfile result = service.getOrCreateProfile(userId);

        assertEquals(userId, result.userId());
        verify(repository).save(any(UserProfileEntity.class));
    }

    @Test
    @DisplayName("Update Profile should Store Update Values")
    void updateProfile_shouldStoreUpdateValues() {
        UUID userId = UUID.randomUUID();
        UserProfileEntity entity = new UserProfileEntity().setUserId(userId);
        UserProfileUpdate update = new UserProfileUpdate(Optional.of("Ada"), Optional.of("Lovelace"),
                Optional.of("ada@example.org"), Optional.of("+491701234567"));
        when(repository.findById(userId)).thenReturn(Optional.of(entity));
        when(repository.save(entity)).thenReturn(entity);

        UserProfile result = service.updateProfile(new UserProfileChange(userId, update));

        assertEquals("Ada", result.firstName());
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Update Profile should Overwrite Existing Value With Null")
    void updateProfile_shouldOverwriteExistingValueWithNull() {
        UUID userId = UUID.randomUUID();
        UserProfileEntity entity = new UserProfileEntity().setUserId(userId)
                                                          .setFirstName("Ada");
        UserProfileUpdate update = new UserProfileUpdate(Optional.empty(), Optional.of("Lovelace"),
                Optional.of("ada@example.org"), Optional.of("+491701234567"));
        when(repository.findById(userId)).thenReturn(Optional.of(entity));
        when(repository.save(entity)).thenReturn(entity);

        UserProfile result = service.updateProfile(new UserProfileChange(userId, update));

        assertNull(result.firstName());
    }

    @Test
    @DisplayName("Get Profile Picture should Return Empty when No Picture Exists")
    void getProfilePicture_shouldReturnEmpty_whenNoPictureExists() {
        UUID userId = UUID.randomUUID();
        when(repository.findById(userId)).thenReturn(Optional.of(new UserProfileEntity().setUserId(userId)));

        Optional<UserProfilePicture> result = service.getProfilePicture(userId);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Update Profile Picture should Store Picture And Return Resource")
    void updateProfilePicture_shouldStorePictureAndReturnResource() throws IOException {
        UUID userId = UUID.randomUUID();
        UserProfileEntity entity = new UserProfileEntity().setUserId(userId);
        ByteArrayOutputStream image = new ByteArrayOutputStream();
        ImageIO.write(new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB), "jpeg", image);
        TrailsScreenshotFile file = new TrailsScreenshotFileBuilder(5L * 1024 * 1024, 1920, 1920).build("avatar.jpg",
                image.toByteArray());
        when(repository.findById(userId)).thenReturn(Optional.of(entity));
        when(repository.save(entity)).thenReturn(entity);

        UserProfilePictureResource result = service.updateProfilePicture(new UserProfilePictureChange(userId, file));

        assertEquals("image/jpeg", result.contentType());
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Delete Profile Picture should Clear Picture Fields")
    void deleteProfilePicture_shouldClearPictureFields() {
        UUID userId = UUID.randomUUID();
        UserProfileEntity entity = new UserProfileEntity().setUserId(userId)
                                                          .setProfilePictureContent(new byte[]{1})
                                                          .setProfilePictureContentType("image/jpeg")
                                                          .setProfilePictureFileName("avatar.jpg");
        when(repository.findById(userId)).thenReturn(Optional.of(entity));

        service.deleteProfilePicture(userId);

        assertNull(entity.getProfilePictureContent());
        verify(repository).save(entity);
    }

    @Test
    @DisplayName("Delete User Data should Delete Existing Profile")
    void deleteUserData_shouldDeleteExistingProfile() {
        UUID userId = UUID.randomUUID();
        UserProfileEntity entity = new UserProfileEntity().setUserId(userId);
        when(repository.findById(userId)).thenReturn(Optional.of(entity));

        service.deleteUserData(userId);

        verify(repository).delete(entity);
    }

    @Test
    @DisplayName("Delete User Data should Ignore Missing Profile")
    void deleteUserData_shouldIgnoreMissingProfile() {
        UUID userId = UUID.randomUUID();
        when(repository.findById(userId)).thenReturn(Optional.empty());

        service.deleteUserData(userId);

        verify(repository, never()).delete(any());
    }

    @Test
    @DisplayName("List Users should Return Paged Profiles")
    void listUsers_shouldReturnPagedProfiles() {
        UUID userId = UUID.randomUUID();
        UserProfileEntity entity = new UserProfileEntity().setUserId(userId)
                                                          .setEmail("admin@example.org");
        when(repository.findAll(PageRequest.of(1, 10))).thenReturn(
                new PageImpl<>(List.of(entity), PageRequest.of(1, 10), 30));

        PagedResult<UserProfile> result = service.listUsers(new UserPage(1, 10));

        assertEquals(userId, result.getContent()
                                   .getFirst()
                                   .userId());
    }

}
