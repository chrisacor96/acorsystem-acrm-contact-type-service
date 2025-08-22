package com.acorsystem.acrm.contact.type.service.infrastructure.controller.handler;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class GlobalExceptionHandlerTest {

    @Test
    void shouldReturnBadRequestWithValidationErrors() {
        // given
        FieldError error1 = new FieldError("objectName", "field1", "must not be blank");
        FieldError error2 = new FieldError("objectName", "field2", "must be greater than 0");

        BindingResult bindingResult = mock(BindingResult.class);
        when(bindingResult.getFieldErrors()).thenReturn(List.of(error1, error2));

        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        GlobalExceptionHandler handler = new GlobalExceptionHandler();

        // when
        ResponseEntity<Map<String, String>> response = handler.handleValidationErrors(ex);

        // then
        assertThat(response.getStatusCodeValue()).isEqualTo(400);
        assertThat(response.getBody()).containsEntry("field1", "must not be blank")
                .containsEntry("field2", "must be greater than 0");
    }

}