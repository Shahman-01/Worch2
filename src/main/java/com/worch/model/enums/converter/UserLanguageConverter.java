package com.worch.model.enums.converter;

import com.worch.model.enums.UserLanguage;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class UserLanguageConverter implements AttributeConverter<UserLanguage, String> {

    @Override
    public String convertToDatabaseColumn(UserLanguage attribute) {
        return attribute == null ? null : attribute.getDbValue();
    }

    @Override
    public UserLanguage convertToEntityAttribute(String dbData) {
        return dbData == null ? null : UserLanguage.fromDbValue(dbData);
    }
}
