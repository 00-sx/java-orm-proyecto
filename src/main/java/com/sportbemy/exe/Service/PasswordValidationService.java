package com.sportbemy.exe.Service;

import org.springframework.stereotype.Service;

@Service
public class PasswordValidationService {

    public boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasUpper = password.chars().anyMatch(Character::isUpperCase);
        boolean hasLower = password.chars().anyMatch(Character::isLowerCase);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        boolean hasSymbol = password.chars().anyMatch(ch -> !Character.isLetterOrDigit(ch));
        
        return hasUpper && hasLower && hasDigit && hasSymbol;
    }
    
    public String getPasswordRequirements() {
        return "La contraseña debe tener al menos 8 caracteres, incluyendo: mayúscula, minúscula, número y símbolo";
    }
}