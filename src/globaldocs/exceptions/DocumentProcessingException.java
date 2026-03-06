package globaldocs.exceptions;

public class DocumentProcessingException extends RuntimeException {

    private final String country;
    private final String documentType;
    private final String format;

    public DocumentProcessingException(String message, String country,
                                       String documentType, String format) {
        super(message);
        this.country = country;
        this.documentType = documentType;
        this.format = format;
    }

    public String getCountry() {
        return country;
    }

    public String getDocumentType() {
        return documentType;
    }

    public String getFormat() {
        return format;
    }

    @Override
    public String toString() {
        return "❌ Error in " + country +
                " | Document: " + documentType +
                " | Format: " + format +
                " | Reason: " + getMessage();
    }
}