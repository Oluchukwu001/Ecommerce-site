package oluGod.Ecommerce.app.validation;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordValidation {



        public static boolean isValidPassword(String password) {
            // Minimum 8 chars, at least one uppercase, one lowercase, one number, one special char
            String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(password);
            return matcher.matches();
        }




}
