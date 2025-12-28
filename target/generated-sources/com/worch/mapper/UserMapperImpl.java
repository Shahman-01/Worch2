package com.worch.mapper;

import com.worch.model.dto.request.RegisterRequest;
import com.worch.model.dto.response.UserProfileResponse;
import com.worch.model.entity.User;
import java.time.OffsetDateTime;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T01:53:26+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(RegisterRequest dto) {
        if ( dto == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.phone( dto.phone() );
        user.firstName( dto.firstName() );
        user.lastName( dto.lastName() );

        return user.build();
    }

    @Override
    public RegisterRequest toDto(User entity) {
        if ( entity == null ) {
            return null;
        }

        String phone = null;
        String firstName = null;
        String lastName = null;

        phone = entity.getPhone();
        firstName = entity.getFirstName();
        lastName = entity.getLastName();

        String login = null;
        String password = null;
        String email = null;

        RegisterRequest registerRequest = new RegisterRequest( phone, login, password, email, firstName, lastName );

        return registerRequest;
    }

    @Override
    public UserProfileResponse toUserProfileResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UUID id = null;
        String phone = null;
        String firstName = null;
        String lastName = null;
        OffsetDateTime createdAt = null;

        id = user.getId();
        phone = user.getPhone();
        firstName = user.getFirstName();
        lastName = user.getLastName();
        createdAt = user.getCreatedAt();

        String login = null;
        String email = null;

        UserProfileResponse userProfileResponse = new UserProfileResponse( id, phone, login, email, firstName, lastName, createdAt );

        return userProfileResponse;
    }
}
