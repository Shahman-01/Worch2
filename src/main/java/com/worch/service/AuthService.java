package com.worch.service;

import com.worch.config.OAuth2Properties;
import com.worch.exceptions.DatabaseOperationException;
import com.worch.exceptions.InvalidPasswordException;
import com.worch.exceptions.KeycloakOperationException;
import com.worch.exceptions.PhoneAlreadyExistsException;
import com.worch.mapper.UserMapper;
import com.worch.model.dto.request.LoginRequest;
import com.worch.model.dto.request.RegisterRequest;
import com.worch.model.dto.response.LoginResponse;
import com.worch.model.entity.User;
import com.worch.model.enums.UserLanguage;
import com.worch.repository.UserRepository;

import com.worch.util.PhoneNormalizer;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.AccessTokenResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final KeycloakService keycloakService;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final OAuth2Properties oauth2Properties;
    private final PhoneNormalizer phoneNormalizer;

    @Transactional
    public void register(@Valid RegisterRequest request) {

        String phoneE164 = phoneNormalizer.toE164(request.phone());
        RegisterRequest normalizedRequest = new RegisterRequest(
                phoneE164,
                request.password(),
                request.email(),
                request.firstName(),
                request.lastName()
        );

        validatePhone(phoneE164);


        User user = userMapper.toEntity(normalizedRequest);
        user.setPhone(phoneE164);
        user.setBirthday(LocalDate.now());
        user.setLanguage(UserLanguage.RU);

        String keycloakUserId = null;

        try {
            keycloakUserId = keycloakService.createUser(normalizedRequest);

            final String idToRollback = keycloakUserId;
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCompletion(int status) {
                    if (status != STATUS_COMMITTED) {
                        try {
                            keycloakService.deleteUserById(idToRollback);
                            log.warn("Транзакция БД откатилась — удалили пользователя из Keycloak id={}", idToRollback);
                        } catch (Exception ex) {
                            // важно: тут нельзя кидать исключение наружу, транзакция уже завершена
                            log.error("Не удалось удалить пользователя из Keycloak после rollback, id={}", idToRollback, ex);
                        }
                    }
                }
            });
            userRepository.saveAndFlush(user);

            log.debug("Пользователь успешно зарегистрирован: {}", phoneE164);

        } catch (KeycloakOperationException e) {
            throw e;
        } catch (Exception e) {
            throw new DatabaseOperationException("Ошибка регистрации пользователя", e);
        }
    }

    public LoginResponse login(LoginRequest request) {
        try {
            String phoneE164 = phoneNormalizer.toE164(request.phone());
            AccessTokenResponse tokenResponse = KeycloakBuilder.builder()
                    .serverUrl(oauth2Properties.getAuthServerUrl())
                    .realm(oauth2Properties.getRealm())
                    .clientId(oauth2Properties.getClientId())
                    .clientSecret(oauth2Properties.getClientSecret())
                    .username(phoneE164)
                    .password(request.password())
                    .build()
                    .tokenManager()
                    .getAccessToken();

            return new LoginResponse(
                    tokenResponse.getToken(),
                    tokenResponse.getRefreshToken()
            );
        } catch (Exception e) {
            log.warn("Неуспешная попытка входа для пользователя '{}': {}", request.phone(), e.getMessage());
            throw new InvalidPasswordException("Неверные учетные данные");
        }
    }

    private void validatePhone(String phone) {
        if (userRepository.existsByPhone(phone)) {
            log.warn("Попытка регистрации с уже существующим телефоном: {}", phone);
            throw new PhoneAlreadyExistsException("Телефон уже занят");
        }
    }

}
