package co.com.sterillan.web.mapper;

import co.com.sterillan.model.user.User;
import co.com.sterillan.web.dto.response.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class WebUserMapper {
    
    public UserResponse toResponse(User user) {
        if (user == null) return null;
        
        return new UserResponse(
            user.getId().toString(),
            user.getUsername(),
            user.getEmail().getValue(),
            user.getRole().name(),
            user.isActive(),
            user.getCreatedAt()
        );
    }
}