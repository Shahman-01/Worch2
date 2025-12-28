package com.worch.mapper;

import com.worch.model.dto.response.StackResponseDto;
import com.worch.model.entity.Stack;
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
public class StackMapperImpl implements StackMapper {

    @Override
    public StackResponseDto toDto(Stack entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        String title = null;
        String description = null;
        boolean published = false;
        OffsetDateTime createdAt = null;

        id = entity.getId();
        title = entity.getTitle();
        description = entity.getDescription();
        published = entity.isPublished();
        createdAt = entity.getCreatedAt();

        UUID creatorId = null;
        boolean isQuiz = false;

        StackResponseDto stackResponseDto = new StackResponseDto( id, title, description, creatorId, isQuiz, published, createdAt );

        return stackResponseDto;
    }
}
