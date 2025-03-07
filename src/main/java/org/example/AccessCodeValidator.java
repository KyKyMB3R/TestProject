package org.example;

class AccessCodeValidator {
    public static void validationCode(String code) {
        if (code.length() < 8) {
            throw new RuntimeException("CODE_TOO_SHORT");
        }
        if(checkCorrect(code)) {
            throw new RuntimeException("INVALID_CODE_FORMAT_EXCEPTION");
        }
        if(extracted(code)) {
            throw new RuntimeException("INVALID_SPECIAL_CHARACTERS_EXCEPTION");
        }
    }
    public static boolean checkCorrect(String code) {
       return code.matches(".*[a-zA-Z].*") && code.matches(".*[0-9].*");

    }
    private static boolean extracted(String code) {
        for (int i = 0; i < code.length(); i++) {
            {
                String specialChars = "!\"&";
                for (char c : specialChars.toCharArray()) {
                    if (code.indexOf(c) != -1) {
                        return true;
                    }

                }
            }
        }
        return false;
    }
}
