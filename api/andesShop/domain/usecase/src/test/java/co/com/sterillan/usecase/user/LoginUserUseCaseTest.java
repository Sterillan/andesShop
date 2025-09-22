package co.com.sterillan.usecase.user;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.port.PasswordEncoder;
import co.com.sterillan.model.port.TokenGenerator;
import co.com.sterillan.model.port.UserRepository;
import co.com.sterillan.model.user.Customer;
import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.Email;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private TokenGenerator tokenGenerator;

    private LoginUserUseCase loginUserUseCase;

    @BeforeEach
    void setUp() {
        loginUserUseCase = new LoginUserUseCase(userRepository, passwordEncoder, tokenGenerator);
    }

    @Test
    void shouldLoginSuccessfullyWithValidCredentials() {
        // Given
        String email = "test@example.com";
        String password = "password123";
        String hashedPassword = "hashedPassword123";
        String expectedToken = "jwt-token";

        Email userEmail = new Email(email);
        User user = new Customer("testuser", userEmail, hashedPassword);

        when(userRepository.findByEmail(userEmail)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(password, hashedPassword)).thenReturn(true);
        when(tokenGenerator.generateToken(user)).thenReturn(expectedToken);

        // When
        String actualToken = loginUserUseCase.execute(email, password);

        // Then
        assertEquals(expectedToken, actualToken);
        verify(userRepository).findByEmail(userEmail);
        verify(passwordEncoder).matches(password, hashedPassword);
        verify(tokenGenerator).generateToken(user);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        // Given
        String email = "nonexistent@example.com";
        String password = "password123";
        Email userEmail = new Email(email);

        when(userRepository.findByEmail(userEmail)).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> loginUserUseCase.execute(email, password)
        );

        assertEquals(Constants.INVALID_CREDENTIALS, exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenPasswordDoesNotMatch() {
        // Given
        String email = "test@example.com";
        String password = "wrongpassword";
        String hashedPassword = "hashedPassword123";

        Email userEmail = new Email(email);
        User user = new Customer("testuser", userEmail, hashedPassword);

        when(userRepository.findByEmail(userEmail)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(password, hashedPassword)).thenReturn(false);

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> loginUserUseCase.execute(email, password)
        );

        assertEquals(Constants.INVALID_CREDENTIALS, exception.getMessage());
    }
}