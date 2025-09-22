package co.com.sterillan.usecase.user;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.port.PasswordEncoder;
import co.com.sterillan.model.port.UserRepository;
import co.com.sterillan.model.user.Customer;
import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.Email;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private RegisterUserUseCase registerUserUseCase;

    @BeforeEach
    void setUp() {
        registerUserUseCase = new RegisterUserUseCase(userRepository, passwordEncoder);
    }

    @Test
    void shouldRegisterUserSuccessfully() {
        // Given
        String username = "testuser";
        String email = "test@example.com";
        String password = "password123";
        String hashedPassword = "hashedPassword123";

        Email userEmail = new Email(email);
        Customer expectedCustomer = new Customer(username, userEmail, hashedPassword);

        when(userRepository.existsByEmail(userEmail)).thenReturn(false);
        when(userRepository.existsByUsername(username)).thenReturn(false);
        when(passwordEncoder.encode(password)).thenReturn(hashedPassword);
        when(userRepository.save(any(Customer.class))).thenReturn(expectedCustomer);

        // When
        User result = registerUserUseCase.execute(username, email, password);

        // Then
        assertNotNull(result);
        assertEquals(username, result.getUsername());
        assertEquals(userEmail, result.getEmail());
        assertEquals(hashedPassword, result.getHashedPassword());

        verify(userRepository).existsByEmail(userEmail);
        verify(userRepository).existsByUsername(username);
        verify(passwordEncoder).encode(password);
        verify(userRepository).save(any(Customer.class));
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {
        // Given
        String username = "testuser";
        String email = "existing@example.com";
        String password = "password123";

        Email userEmail = new Email(email);

        when(userRepository.existsByEmail(userEmail)).thenReturn(true);

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> registerUserUseCase.execute(username, email, password)
        );

        assertEquals(Constants.EMAIL_ALREADY_EXISTS, exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenUsernameAlreadyExists() {
        // Given
        String username = "existinguser";
        String email = "test@example.com";
        String password = "password123";

        Email userEmail = new Email(email);

        when(userRepository.existsByEmail(userEmail)).thenReturn(false);
        when(userRepository.existsByUsername(username)).thenReturn(true);

        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> registerUserUseCase.execute(username, email, password)
        );

        assertEquals("Username already exists", exception.getMessage());
    }
}