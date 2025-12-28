package com.worch.model.entity;



import java.time.LocalDate;

import java.time.OffsetDateTime;

import java.util.UUID;

import com.worch.model.enums.UserLanguage;
import com.worch.model.enums.converter.UserLanguageConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "phone", nullable = false, length = 16)
    private String phone;

    @Column(name = "first_name", nullable = false, length = 30)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 150)
    private String lastName;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "birthday", nullable = false)
    private LocalDate birthday;

    @Convert(converter = UserLanguageConverter.class)
    @Column(name = "language", nullable = false, length = 10)
    private UserLanguage language;


    @Column(name = "created_at", nullable = false, updatable = false, insertable = false)
    private OffsetDateTime createdAt;
}
