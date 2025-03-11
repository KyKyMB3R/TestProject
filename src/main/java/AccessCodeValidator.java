public class AccessCodeValidator {


    public void validateCode(String code) {
        if (code.length() < 8) {
            throw new RuntimeException("CODE_TOO_SHORT");
        }
        if (!checkCorrect(code)) {
            throw new RuntimeException("INVALID_CODE_FORMAT_EXCEPTION");
        }
        if (validateCharacters(code)) {
            throw new RuntimeException("INVALID_SPECIAL_CHARACTERS_EXCEPTION");
        }

    }

    public boolean checkCorrect(String code) {
        return code.matches(".*[a-zA-Z].*") && code.matches(".*[0-9].*");
    }

    public boolean validateCharacters(String code) {
        String specialChars = "!\"&";
        for (char c : specialChars.toCharArray()) {
            if (code.indexOf(c) != -1) {
                return true;
            }
        }
        return false;
    }
}