import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccessCodeValidatorTest {
    @Test
    void testValidCode() {
        String validCode = "Abc12345";
        Assertions.assertDoesNotThrow(() -> {
                    new AccessCodeValidator().validateCode(validCode);
                }
        );
    }

    @Test
    void testTooShortCode() {
        String shortCode = "Abc123";
        RuntimeException exception = Assertions.assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(shortCode));

        assertEquals("CODE_TOO_SHORT", exception.getMessage());
    }

    @Test
    void testMissingLetter() {
        String noLetter = "12345678";
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(noLetter));
        assertEquals("INVALID_CODE_FORMAT_EXCEPTION", exception.getMessage());
    }

    @Test
    void testMissingDigit() {
        String noDigit = "ABCDEFGG";
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(noDigit));
        assertEquals("INVALID_CODE_FORMAT_EXCEPTION", exception.getMessage());
    }

    @Test
    void testSpecialCharacterExclamationMark() {
        String codeWithExclamation = "Abc!1234";
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(codeWithExclamation));
        assertEquals("INVALID_SPECIAL_CHARACTERS_EXCEPTION", exception.getMessage());
    }

    @Test
    void testSpecialCharacterAmpersand() {
        String codeWithAmpersand = "Abc&1234";
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(codeWithAmpersand));
        assertEquals("INVALID_SPECIAL_CHARACTERS_EXCEPTION", exception.getMessage());
    }

    @Test
    void testSpecialCharacterQuotationMark() {
        String codeWithQuote = "Abc\"1234";
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(codeWithQuote));
        assertEquals("INVALID_SPECIAL_CHARACTERS_EXCEPTION", exception.getMessage());
    }
}