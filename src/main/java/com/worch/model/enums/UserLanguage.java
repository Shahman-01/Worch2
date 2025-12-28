package com.worch.model.enums;

import lombok.Getter;

@Getter
public enum UserLanguage {
    EN("en"),
    RU("ru"),
    DE("de"),
    FR("fr"),
    ES("es"),
    EN_US("en-US"),
    EN_GB("en-GB"),
    RU_RU("ru-RU");

    private final String dbValue;

    UserLanguage(String dbValue) {
        this.dbValue = dbValue;
    }

    public static UserLanguage fromDbValue(String value) {
        for (UserLanguage l : values()) {
            if (l.dbValue.equalsIgnoreCase(value)) return l;
        }
        throw new IllegalArgumentException("Unsupported language: " + value);
    }
}
