package com.worch.util;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PhoneNormalizer {

    private static final PhoneNumberUtil UTIL = PhoneNumberUtil.getInstance();

    private final String defaultRegion;

    public PhoneNormalizer(@Value("${app.phone.default-region:RU}") String defaultRegion) {
        this.defaultRegion = defaultRegion;
    }

    public String toE164(String raw) {
        if (raw == null) throw new ValidationException("phone is null");

        String cleaned = raw.trim();

        try {
            Phonenumber.PhoneNumber number = UTIL.parse(cleaned, defaultRegion);

            if (!UTIL.isValidNumber(number)) {
                throw new ValidationException("Некорректный номер телефона");
            }

            return UTIL.format(number, PhoneNumberUtil.PhoneNumberFormat.E164);
        } catch (NumberParseException e) {
            throw new ValidationException("Некорректный формат номера телефона");
        }
    }
}
