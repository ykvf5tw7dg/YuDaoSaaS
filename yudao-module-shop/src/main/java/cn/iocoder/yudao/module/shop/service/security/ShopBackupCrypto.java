package cn.iocoder.yudao.module.shop.service.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import org.springframework.util.StringUtils;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;

final class ShopBackupCrypto {

    private static final String FORMAT = "SHOP_BACKUP_AES_GCM";
    private static final String KDF = "PBKDF2WithHmacSHA256";
    private static final String CIPHER = "AES/GCM/NoPadding";
    private static final int VERSION = 1;
    private static final int ITERATIONS = 120_000;
    private static final int KEY_BITS = 256;
    private static final int SALT_BYTES = 16;
    private static final int IV_BYTES = 12;
    private static final int GCM_TAG_BITS = 128;
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private ShopBackupCrypto() {
    }

    static void encryptToFile(ObjectMapper objectMapper, Path path, Object data, String password) throws Exception {
        validatePassword(password);
        byte[] salt = randomBytes(SALT_BYTES);
        byte[] iv = randomBytes(IV_BYTES);
        SecretKeySpec key = deriveKey(password, salt);

        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(GCM_TAG_BITS, iv));
        byte[] plainBytes = objectMapper.writeValueAsBytes(data);
        byte[] cipherBytes = cipher.doFinal(plainBytes);

        EncryptedBackupEnvelope envelope = new EncryptedBackupEnvelope();
        envelope.setFormat(FORMAT);
        envelope.setVersion(VERSION);
        envelope.setKdf(KDF);
        envelope.setIterations(ITERATIONS);
        envelope.setSalt(Base64.getEncoder().encodeToString(salt));
        envelope.setIv(Base64.getEncoder().encodeToString(iv));
        envelope.setCipherText(Base64.getEncoder().encodeToString(cipherBytes));
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), envelope);
    }

    static <T> T decryptFromFile(ObjectMapper objectMapper, Path path, Class<T> type, String password) throws Exception {
        validatePassword(password);
        EncryptedBackupEnvelope envelope = objectMapper.readValue(path.toFile(), EncryptedBackupEnvelope.class);
        if (!FORMAT.equals(envelope.getFormat()) || envelope.getVersion() == null || envelope.getVersion() != VERSION) {
            throw new IllegalArgumentException("备份文件格式不正确");
        }
        byte[] salt = Base64.getDecoder().decode(envelope.getSalt());
        byte[] iv = Base64.getDecoder().decode(envelope.getIv());
        byte[] cipherBytes = Base64.getDecoder().decode(envelope.getCipherText());
        SecretKeySpec key = deriveKey(password, salt);

        Cipher cipher = Cipher.getInstance(CIPHER);
        cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(GCM_TAG_BITS, iv));
        byte[] plainBytes = cipher.doFinal(cipherBytes);
        return objectMapper.readValue(plainBytes, type);
    }

    static boolean isEncryptedBackup(Path path) throws Exception {
        String content = Files.readString(path, StandardCharsets.UTF_8);
        return content.contains("\"format\"") && content.contains(FORMAT);
    }

    private static byte[] randomBytes(int size) {
        byte[] bytes = new byte[size];
        SECURE_RANDOM.nextBytes(bytes);
        return bytes;
    }

    private static SecretKeySpec deriveKey(String password, byte[] salt) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance(KDF);
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_BITS);
        return new SecretKeySpec(factory.generateSecret(spec).getEncoded(), "AES");
    }

    private static void validatePassword(String password) {
        if (!StringUtils.hasText(password)) {
            throw new IllegalArgumentException("数据库密码不能为空");
        }
    }

    @Data
    private static class EncryptedBackupEnvelope {
        private String format;
        private Integer version;
        private String kdf;
        private Integer iterations;
        private String salt;
        private String iv;
        private String cipherText;
    }

}
