package globaldocs.documents;

import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

public class TaxDeclaration extends Document {

    public TaxDeclaration(DocumentFormat format, Country country) {
        super(DocumentType.TAX_DECLARATION, format, country);
    }

    @Override
    protected void executeProcessingSteps() {
        System.out.println("      → Loading fiscal period data...");
        System.out.println("      → Calculating total taxable income...");
        System.out.println("      → Applying deductions and exemptions...");
        System.out.println("      → Submitting to national tax authority...");
    }
}
