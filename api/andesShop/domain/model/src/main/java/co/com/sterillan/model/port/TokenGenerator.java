package co.com.sterillan.model.port;

import co.com.sterillan.model.user.User;

public interface TokenGenerator {
    String generateToken(User user);
    boolean validateToken(String token);
    String extractUsernameFromToken(String token);
}