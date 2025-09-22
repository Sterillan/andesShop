package co.com.sterillan.model.port;

import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.Email;
import co.com.sterillan.model.valueobject.UserId;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(UserId id);
    Optional<User> findByEmail(Email email);
    Optional<User> findByUsername(String username);
    boolean existsByEmail(Email email);
    boolean existsByUsername(String username);
    void deleteById(UserId id);
}