package com.worch.mapper;

import com.worch.model.dto.response.ChannelResponseDto;
import com.worch.model.entity.Channel;
import java.time.LocalDateTime;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-26T16:56:40+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class ChannelMapperImpl implements ChannelMapper {

    @Override
    public ChannelResponseDto toDto(Channel channel) {
        if ( channel == null ) {
            return null;
        }

        UUID id = null;
        String name = null;
        String description = null;
        String password = null;
        boolean ageRestricted = false;
        LocalDateTime createdAt = null;

        id = channel.getId();
        name = channel.getName();
        description = channel.getDescription();
        password = channel.getPassword();
        if ( channel.getAgeRestricted() != null ) {
            ageRestricted = channel.getAgeRestricted();
        }
        createdAt = map( channel.getCreatedAt() );

        boolean is = false;
        UUID ownerId = null;

        ChannelResponseDto channelResponseDto = new ChannelResponseDto( id, name, description, is, password, ageRestricted, ownerId, createdAt );

        return channelResponseDto;
    }
}
