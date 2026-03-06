package globaldocs.exceptions;

public class UnsupportedDocumentTypeException extends DocumentProcessingException {

    public UnsupportedDocumentTypeException(String country, String documentType, String format) {
        super(
                "The document type " + documentType + " is not supported in " + country,
                country,
                documentType,
                format
        );
    }
}
