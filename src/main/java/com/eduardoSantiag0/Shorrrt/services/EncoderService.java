package com.eduardoSantiag0.Shorrrt.services;

import org.springframework.stereotype.Component;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

@Component
public class EncoderService {

    private static final String BASE62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int CODE_LENGTH = 7;
    private static final SecureRandom RANDOM = new SecureRandom();

    public String encode62(String original) {
        try {
            // Adiciona um sufixo aleatório para tornar o resultado imprevisível
            String salted = original + generateRandomSuffix(4); // Ex: "https://..." + "A7xZ"

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(salted.getBytes(StandardCharsets.UTF_8));

            BigInteger number = new BigInteger(1, hash);
            StringBuilder sb = new StringBuilder();
            BigInteger base = BigInteger.valueOf(62);

            while (number.compareTo(BigInteger.ZERO) > 0) {
                int remainder = number.mod(base).intValue();
                sb.append(BASE62.charAt(remainder));
                number = number.divide(base);
            }

            String encoded = sb.reverse().toString();

            if (encoded.length() > CODE_LENGTH) {
                encoded = encoded.substring(0, CODE_LENGTH);
            } else if (encoded.length() < CODE_LENGTH) {
                encoded = String.format("%1$" + CODE_LENGTH + "s", encoded).replace(' ', '0');
            }

            return encoded;

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Erro ao gerar hash SHA-256", e);
        }
    }

    private String generateRandomSuffix(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(BASE62.charAt(RANDOM.nextInt(BASE62.length())));
        }
        return sb.toString();
    }
}