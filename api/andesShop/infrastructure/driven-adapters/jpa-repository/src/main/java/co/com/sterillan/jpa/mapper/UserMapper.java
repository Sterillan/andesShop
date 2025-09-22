package co.com.sterillan.jpa.mapper;

import co.com.sterillan.jpa.entity.AdminEntity;
import co.com.sterillan.jpa.entity.CustomerEntity;
import co.com.sterillan.jpa.entity.UserEntity;
import co.com.sterillan.model.enums.UserRole;
import co.com.sterillan.model.user.Admin;
import co.com.sterillan.model.user.Customer;
import co.com.sterillan.model.user.User;
import co.com.sterillan.model.valueobject.Email;
import co.com.sterillan.model.valueobject.UserId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    
    @Mapping(target = "id", source = "id.value")
    @Mapping(target = "email", source = "email.value")
    @Mapping(target = "passwordHash", source = "hashedPassword")
    @Mapping(target = "role", source = "role")
    CustomerEntity toCustomerEntity(Customer customer);
    
    @Mapping(target = "id", source = "id.value")
    @Mapping(target = "email", source = "email.value")
    @Mapping(target = "passwordHash", source = "hashedPassword")
    @Mapping(target = "role", source = "role")
    AdminEntity toAdminEntity(Admin admin);
    
    default Customer toCustomerDomain(CustomerEntity entity) {
        if (entity == null) return null;
        
        return new Customer(
            new UserId(entity.getId()),
            entity.getUsername(),
            new Email(entity.getEmail()),
            entity.getPasswordHash(),
            entity.getShippingAddress(),
            entity.getPhoneNumber()
        );
    }
    
    default Admin toAdminDomain(AdminEntity entity) {
        if (entity == null) return null;
        
        return new Admin(
            new UserId(entity.getId()),
            entity.getUsername(),
            new Email(entity.getEmail()),
            entity.getPasswordHash(),
            entity.getPermissions()
        );
    }
    
    default User toDomain(UserEntity entity) {
        if (entity == null) return null;
        
        if (entity instanceof CustomerEntity) {
            return toCustomerDomain((CustomerEntity) entity);
        } else if (entity instanceof AdminEntity) {
            return toAdminDomain((AdminEntity) entity);
        }
        throw new IllegalArgumentException("Unknown user entity type: " + entity.getClass());
    }
    
    default UserEntity toEntity(User user) {
        if (user == null) return null;
        
        if (user instanceof Customer) {
            return toCustomerEntity((Customer) user);
        } else if (user instanceof Admin) {
            return toAdminEntity((Admin) user);
        }
        throw new IllegalArgumentException("Unknown user domain type: " + user.getClass());
    }
    
    // Enum mappings
    default UserRole mapToEnum(UserEntity.UserRole entityRole) {
        return entityRole != null ? UserRole.valueOf(entityRole.name()) : null;
    }
    
    default UserEntity.UserRole mapToEntity(UserRole domainRole) {
        return domainRole != null ? UserEntity.UserRole.valueOf(domainRole.name()) : null;
    }
}