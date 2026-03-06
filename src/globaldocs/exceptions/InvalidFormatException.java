package globaldocs.exceptions;

public class InvalidFormatException extends DocumentProcessingException {

    public InvalidFormatException(String country, String documentType, String format) {
        super(
                "The format " + format + " is not allowed in " + country,
                country,
                documentType,
                format
        );
    }
}