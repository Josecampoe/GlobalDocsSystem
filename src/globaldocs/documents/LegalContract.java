package globaldocs.documents;

import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

public class LegalContract extends Document {

    public LegalContract(DocumentFormat format, Country country) {
        super(DocumentType.LEGAL_CONTRACT, format, country);
    }

    @Override
    protected void executeProcessingSteps() {
        System.out.println("      → Verifying party signatures...");
        System.out.println("      → Validating legal clauses by country law...");
        System.out.println("      → Registering contract number...");
        System.out.println("      → Archiving in legal repository...");
    }
}