package globaldocs.documents;

import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;
import globaldocs.enums.SecurityLevel;
import globaldocs.security.DocumentEncryptor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public abstract class Document {

    private final String documentId;
    private final DocumentType type;
    private final DocumentFormat format;
    private final Country country;
    private final LocalDateTime createdAt;
    private final SecurityLevel securityLevel;
    private boolean processed;

    public Document(DocumentType type, DocumentFormat format, Country country) {
        this.documentId    = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.type          = type;
        this.format        = format;
        this.country       = country;
        this.createdAt     = LocalDateTime.now();
        this.securityLevel = assignSecurityLevel(type);
        this.processed     = false;
    }

    protected abstract void executeProcessingSteps();

    public final void process() {
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  Processing Document ID: " + documentId);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("[1/5] 📋 Validating document structure...");
        System.out.println("      Type    : " + type.getDisplayName());
        System.out.println("      Format  : " + format.getExtension());
        System.out.println("      Country : " + country.getFlag() + " " + country.getDisplayName());

        System.out.println("[2/5] 🌍 Verifying regulations for " + country.getDisplayName() + "...");
        executeProcessingSteps();

        System.out.println("[3/5] 🔐 Encrypting document...");
        DocumentEncryptor.EncryptionResult result =
                DocumentEncryptor.getInstance().encrypt(documentId, securityLevel);
        System.out.println("      " + result.toString());

        System.out.println("[4/5] 💾 Applying format " + format.getExtension() + "...");
        System.out.println("[5/5] ✅ Document processed and secured!");

        this.processed = true;
    }

    private SecurityLevel assignSecurityLevel(DocumentType type) {
        return switch (type) {
            case LEGAL_CONTRACT, FINANCIAL_REPORT -> SecurityLevel.CRITICAL;
            case ELECTRONIC_INVOICE,
                 DIGITAL_CERTIFICATE,
                 TAX_DECLARATION               -> SecurityLevel.HIGH;
        };
    }

    public String getDocumentId()           { return documentId; }
    public DocumentType getType()           { return type; }
    public DocumentFormat getFormat()       { return format; }
    public Country getCountry()             { return country; }
    public SecurityLevel getSecurityLevel() { return securityLevel; }
    public boolean isProcessed()            { return processed; }

    public String getCreatedAt() {
        return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @Override
    public String toString() {
        return "[" + documentId + "] " + type.getDisplayName() +
                " (" + format.getExtension() + ") - " +
                country.getFlag() + " " + country.getDisplayName();
    }
}