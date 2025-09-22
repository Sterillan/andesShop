package co.com.sterillan.usecase.user;

import co.com.sterillan.model.constants.Constants;
import co.com.sterillan.model.port.PasswordEncoder;
import co.com.sterillan.model.port.TokenGenerator;
import co.com.sterillan.model.port.UserRepository;
import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.Email;

public class LoginUserUseCase {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenGenerator tokenGenerator;
    
    public LoginUserUseCase(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           TokenGenerator tokenGenerator) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenGenerator = tokenGenerator;
    }
    
    public String execute(String email, String password) {
        Email userEmail = new Email(email);
        
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new IllegalArgumentException(Constants.INVALID_CREDENTIALS));
        
        if (!user.isActive()) {
            throw new IllegalStateException("User account is deactivated");
        }
        
        if (!passwordEncoder.matches(password, user.getHashedPassword())) {
            throw new IllegalArgumentException(Constants.INVALID_CREDENTIALS);
        }
        
        return tokenGenerator.generateToken(user);
    }
}