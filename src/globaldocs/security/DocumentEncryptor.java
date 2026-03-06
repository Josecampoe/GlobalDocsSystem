package globaldocs.security;

import globaldocs.enums.SecurityLevel;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.HexFormat;

public class DocumentEncryptor {

    private static DocumentEncryptor instance;

    private DocumentEncryptor() {}

    public static DocumentEncryptor getInstance() {
        if (instance == null) {
            instance = new DocumentEncryptor();
        }
        return instance;
    }

    public EncryptionResult encrypt(String documentId, SecurityLevel level) {
        try {
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

            String rawData = documentId + "_" + level.name() + "_" + timestamp;

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(
                    rawData.getBytes(StandardCharsets.UTF_8)
            );

            String hash = HexFormat.of().formatHex(hashBytes).toUpperCase();

            String encryptionKey = Base64.getEncoder()
                    .encodeToString((documentId + level.name()).getBytes())
                    .substring(0, 16)
                    .toUpperCase();

            return new EncryptionResult(hash.substring(0, 16), encryptionKey, level, timestamp);

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Encryption algorithm not available", e);
        }
    }

    public static class EncryptionResult {
        private final String hash;
        private final String encryptionKey;
        private final SecurityLevel level;
        private final String timestamp;

        public EncryptionResult(String hash, String encryptionKey,
                                SecurityLevel level, String timestamp) {
            this.hash          = hash;
            this.encryptionKey = encryptionKey;
            this.level         = level;
            this.timestamp     = timestamp;
        }

        public String getHash()          { return hash; }
        public String getEncryptionKey() { return encryptionKey; }
        public SecurityLevel getLevel()  { return level; }
        public String getTimestamp()     { return timestamp; }

        @Override
        public String toString() {
            return "🔐 Security Level : " + level.getDisplayName() + "\n" +
                    "   Hash           : " + hash                   + "\n" +
                    "   Encryption Key : " + encryptionKey          + "\n" +
                    "   Encrypted at   : " + timestamp;
        }
    }
}