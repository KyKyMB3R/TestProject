import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;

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
        String shortCode = "bbbb5";
        Assertions.assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(shortCode),
                "CODE_TOO_SHORT");
    }

    @Test
    void testMissingNoLetter() {
        String noLetter = "12345678";


        assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(noLetter),
                "INVALID_CODE_FORMAT_EXCEPTION");
    }

    @Test
    void testMissingNoDigit() {
        String noDigit = "JapanMiss";
        assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(noDigit),
                "INVALID_CODE_FORMAT_EXCEPTION");
    }

    @Test
    void testSpecialCharacters() {
        String codeWithExclamation = "Abc!1234";
        String codeWithAmpersand = "Abc&1234";
        String codeWithQuote = "Abc\"1234";

        assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(codeWithExclamation),
                "INVALID_SPECIAL_CHARACTERS_EXCEPTION");

        assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(codeWithAmpersand),
                "INVALID_SPECIAL_CHARACTERS_EXCEPTION");

        assertThrows(RuntimeException.class,
                () -> new AccessCodeValidator().validateCode(codeWithQuote),
                "INVALID_SPECIAL_CHARACTERS_EXCEPTION");
    }

    @Test
    void testCheckCorrectMethod() {
        assertTrue(new AccessCodeValidator().checkCorrect("Abc12345"));
        assertFalse(new AccessCodeValidator().checkCorrect("Abcdefgh"));
        assertFalse(new AccessCodeValidator().checkCorrect("12345678"));
    }

    @Test
    void testValidateCharactersMethod() {
        assertFalse(new AccessCodeValidator().validateCharacters("Abc12345"));
        assertTrue(new AccessCodeValidator().validateCharacters("Abc!1234"));
        assertTrue(new AccessCodeValidator().validateCharacters("Abc&1234"));
        assertTrue(new AccessCodeValidator().validateCharacters("Abc\"1234"));
    }
}