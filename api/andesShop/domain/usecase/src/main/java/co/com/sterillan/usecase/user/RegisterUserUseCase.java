package co.com.sterillan.usecase.user;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.port.PasswordEncoder;
import co.com.sterillan.model.port.UserRepository;
import co.com.sterillan.model.user.Customer;
import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.Email;

public class RegisterUserUseCase {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public RegisterUserUseCase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    public User execute(String username, String email, String password) {
        // Create value objects (validation happens inside)
        Email userEmail = new Email(email);
        
        // Application-level validations
        validateEmailUniqueness(userEmail);
        validateUsernameUniqueness(username);
        
        String hashedPassword = passwordEncoder.encode(password);
        
        // Entity creation (validation happens in constructor)
        Customer customer = new Customer(username, userEmail, hashedPassword);
        
        return userRepository.save(customer);
    }
    
    private void validateEmailUniqueness(Email email) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(Constants.EMAIL_ALREADY_EXISTS);
        }
    }
    
    private void validateUsernameUniqueness(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }
    }
}