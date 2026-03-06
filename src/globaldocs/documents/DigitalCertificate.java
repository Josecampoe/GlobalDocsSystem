package globaldocs.documents;

import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

public class DigitalCertificate extends Document {

    public DigitalCertificate(DocumentFormat format, Country country) {
        super(DocumentType.DIGITAL_CERTIFICATE, format, country);
    }

    @Override
    protected void executeProcessingSteps() {
        System.out.println("      → Verifying digital signature...");
        System.out.println("      → Validating certificate authority chain...");
        System.out.println("      → Checking expiration date...");
        System.out.println("      → Registering in trusted certificate store...");
    }
}