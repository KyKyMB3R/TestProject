import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.*;

class AccessCodeValidatorTest {

    @Test
    void testValidCode() {
        String validCode = "Abc12345";
       Assertions.assertDoesNotThrow(() -> {
                   new AccessCodeValidator().validationCode(validCode);
               }
       );
    }

    @Test
    void testTooShortCode() {
        String shortCode = "Abc123";
        Assertions.assertThrows(RuntimeException.class,
                () -> AccessCodeValidator.validationCode(shortCode),
                "CODE_TOO_SHORT");
    }

    @Test
    void testMissingLetterOrDigit() {
        String noLetter = "12345678";
        String noDigit = "ABCDEFGG";

        assertThrows(RuntimeException.class,
                () -> AccessCodeValidator.validationCode(noLetter),
                "INVALID_CODE_FORMAT_EXCEPTION");

        assertThrows(RuntimeException.class,
                () -> AccessCodeValidator.validationCode(noDigit),
                "INVALID_CODE_FORMAT_EXCEPTION");
    }

    @Test
    void testSpecialCharacters() {
        String codeWithExclamation = "Abc!1234";
        String codeWithAmpersand = "Abc&1234";
        String codeWithQuote = "Abc\"1234";

        assertThrows(RuntimeException.class,
                () -> AccessCodeValidator.validationCode(codeWithExclamation),
                "INVALID_SPECIAL_CHARACTERS_EXCEPTION");

        assertThrows(RuntimeException.class,
                () -> AccessCodeValidator.validationCode(codeWithAmpersand),
                "INVALID_SPECIAL_CHARACTERS_EXCEPTION");

        assertThrows(RuntimeException.class,
                () -> AccessCodeValidator.validationCode(codeWithQuote),
                "INVALID_SPECIAL_CHARACTERS_EXCEPTION");
    }

    @Test
    void testNullInput() {
        assertThrows(RuntimeException.class,
                () -> AccessCodeValidator.validationCode(null));
    }

    @Test
    void testCheckCorrectMethod() {
        assertTrue(AccessCodeValidator.checkCorrect("Abc12345"));
        assertFalse(AccessCodeValidator.checkCorrect("Abcdefgh"));
        assertFalse(AccessCodeValidator.checkCorrect("12345678"));
    }

    @Test
    void testExtractedMethod() {
        assertFalse(AccessCodeValidator.extracted("Abc12345"));
        assertTrue(AccessCodeValidator.extracted("Abc!1234"));
        assertTrue(AccessCodeValidator.extracted("Abc&1234"));
        assertTrue(AccessCodeValidator.extracted("Abc\"1234"));
    }
}