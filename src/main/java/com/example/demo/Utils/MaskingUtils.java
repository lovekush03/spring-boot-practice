package com.example.demo.Utils;

import com.example.demo.entity.User2;

public class MaskingUtils {
    public static User2 maskUserDetails(User2 unmaskedUser) {
        String maskedEmail = maskEmail(unmaskedUser.getEmail());
        String maskedPhone = maskPhone(unmaskedUser.getPhone());
        String maskedCardNumber = maskCardNumber(unmaskedUser.getCardNumber());

        User2 maskedUser = new User2();
        maskedUser.setId(unmaskedUser.getId());
        maskedUser.setName(unmaskedUser.getName());
        maskedUser.setEmail(maskedEmail);
        maskedUser.setPhone(maskedPhone);
        maskedUser.setCardNumber(maskedCardNumber);

        return maskedUser;
    }

    public static String maskEmail(String unmaskedEmail) {
        if (!unmaskedEmail.contains("@")) return "****";
        String[] parts = unmaskedEmail.split("@");
        return parts[0].charAt(0) + "***@" + parts[1];
    }

    public static String maskPhone(String unmaskedPhone) {
        if (unmaskedPhone.length() < 4) return "****";
        return "*****" + unmaskedPhone.substring(unmaskedPhone.length() - 4);
    }

    public static String maskCardNumber(String unmaskedCardNumber) {
        if (unmaskedCardNumber.length() < 4) return "****";
        return "XXXX-XXXX-XXXX-" + unmaskedCardNumber.substring(unmaskedCardNumber.length() - 4);
    }
}
