package globaldocs.documents;

import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

public class ElectronicInvoice extends Document {

    public ElectronicInvoice(DocumentFormat format, Country country) {
        super(DocumentType.ELECTRONIC_INVOICE, format, country);
    }

    @Override
    protected void executeProcessingSteps() {
        System.out.println("      → Validating tax identification number...");
        System.out.println("      → Calculating VAT and withholdings...");
        System.out.println("      → Generating CUFE/fiscal folio...");
        System.out.println("      → Sending to tax authority (DIAN/SAT/AFIP/SII)...");
    }
}