package globaldocs.documents;

import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

public class FinancialReport extends Document {

    public FinancialReport(DocumentFormat format, Country country) {
        super(DocumentType.FINANCIAL_REPORT, format, country);
    }

    @Override
    protected void executeProcessingSteps() {
        System.out.println("      → Validating accounting entries...");
        System.out.println("      → Applying IFRS/local standards for " + getCountry().getDisplayName() + "...");
        System.out.println("      → Generating balance summary...");
        System.out.println("      → Encrypting financial data...");
    }
}