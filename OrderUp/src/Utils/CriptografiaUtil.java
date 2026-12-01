package utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Disponibiliza funções auxiliares relacionadas à proteção de senhas por meio de hash.
 */
public class CriptografiaUtil {

    // Gera o hash da senha recebida para evitar armazenar ou comparar a senha em texto puro.
    public static String gerarHash(String senha) {
        if (senha == null || senha.isEmpty()) {
            return "";
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] messageDigest = md.digest(senha.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                hexString.append(String.format("%02x", 0xFF & b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Erro ao gerar hash SHA-256", e);
        }
    }
}