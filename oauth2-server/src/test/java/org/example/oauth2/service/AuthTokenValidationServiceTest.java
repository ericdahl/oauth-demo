package org.example.oauth2.service;

import org.example.oauth2.exception.MissingAuthorizationHeaderException;
import org.example.oauth2.model.Token;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

public class AuthTokenValidationServiceTest {


    private static final Token GOOD_TOKEN = Mockito.mock(Token.class);

    private AuthTokenValidationService service;

    @BeforeEach
    public void setUp() throws Exception {
        final TokenService mockTokenService = Mockito.mock(TokenService.class);
        service = new AuthTokenValidationService(mockTokenService);

        when(mockTokenService.validate("123")).thenReturn(GOOD_TOKEN);
    }

    @Test
    public void shouldParseGoodHeader() throws Exception {
        assertThat(service.validate("Bearer 123"), is(GOOD_TOKEN));
    }

    @Test
    public void shouldGiveErrorForMissingHeader() throws Exception {
        assertThrows(MissingAuthorizationHeaderException.class, () -> service.validate(null));
    }

    @Test
    public void shouldGiveErrorForMissingToken() throws Exception {
        assertThrows(MissingAuthorizationHeaderException.class, () -> service.validate("Bearer"));
    }

    @Test
    public void shouldGiveErrorForMalformedToken() throws Exception {
        assertThrows(MissingAuthorizationHeaderException.class, () -> service.validate("Bear one"));
    }

    @Test
    public void shouldGiveErrorForMalformedTokenWithExtraStuff() throws Exception {
        assertThrows(MissingAuthorizationHeaderException.class, () -> service.validate("Bearer 1234 567"));
    }

}