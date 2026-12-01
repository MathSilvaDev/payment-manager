package com.math.payment.application.appSettings.service;

import com.math.payment.application.appSettings.dto.request.EditAppSettingsRequest;
import com.math.payment.application.appSettings.dto.response.AppSettingsResponse;
import com.math.payment.domain.appSettings.entity.AppSettings;
import com.math.payment.domain.appSettings.repository.AppSettingsRepository;
import com.math.payment.infrastructure.exception.appSettings.InternalNotFoundAppSettingsException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AppSettingsServiceImplTest {

    @Mock
    private AppSettingsRepository appSettingsRepository;

    @InjectMocks
    private AppSettingsServiceImpl appSettingsService;

    @Nested
    class Find{

        @Test
        void shouldFindSuccessfully(){
            AppSettings appSettings = new AppSettings(BigDecimal.ZERO);

            when(appSettingsRepository.findFirstBy())
                    .thenReturn(Optional.of(appSettings));

            AppSettingsResponse appResponse = appSettingsService.find();

            verify(appSettingsRepository).findFirstBy();

            assertEquals(appSettings.getInitialAmount(), appResponse.initialAmount());
        }

        @Test
        void shouldThrowIfNotFound(){
            when(appSettingsRepository.findFirstBy())
                    .thenReturn(Optional.empty());

            assertThrows(InternalNotFoundAppSettingsException.class,
                    () -> appSettingsService.find());

        }
    }

    @Nested
    class Edit{

        @Test
        void shouldEditSuccessfully(){

            EditAppSettingsRequest appRequest = new EditAppSettingsRequest(BigDecimal.ONE);
            AppSettings appSettings = new AppSettings(BigDecimal.ZERO);

            when(appSettingsRepository.findFirstBy())
                    .thenReturn(Optional.of(appSettings));

            assertEquals(BigDecimal.ZERO, appSettings.getInitialAmount());

            appSettingsService.edit(appRequest);

            verify(appSettingsRepository).findFirstBy();

            assertEquals(BigDecimal.ONE, appSettings.getInitialAmount());
        }

        @Test
        void shouldThrowIfNotFound(){
            EditAppSettingsRequest appRequest = new EditAppSettingsRequest(BigDecimal.ONE);

            when(appSettingsRepository.findFirstBy())
                    .thenReturn(Optional.empty());

            assertThrows(InternalNotFoundAppSettingsException.class,
                    () -> appSettingsService.edit(appRequest));
        }
    }

}