package globaldocs.factory;

import globaldocs.documents.*;
import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

import java.util.Arrays;
import java.util.List;

public class ChileDocumentFactory extends DocumentFactory {

    @Override
    public Country getCountry() {
        return Country.CHILE;
    }

    @Override
    protected List<DocumentType> getAllowedDocumentTypes() {
        return Arrays.asList(
                DocumentType.ELECTRONIC_INVOICE,
                DocumentType.LEGAL_CONTRACT,
                DocumentType.FINANCIAL_REPORT,
                DocumentType.DIGITAL_CERTIFICATE,
                DocumentType.TAX_DECLARATION
        );
    }

    @Override
    protected List<DocumentFormat> getAllowedFormats() {
        return Arrays.asList(
                DocumentFormat.PDF,
                DocumentFormat.DOC,
                DocumentFormat.DOCX,
                DocumentFormat.TXT
        );
    }

    @Override
    protected Document buildDocument(DocumentType type, DocumentFormat format) {
        return switch (type) {
            case ELECTRONIC_INVOICE  -> new ElectronicInvoice(format, Country.CHILE);
            case LEGAL_CONTRACT      -> new LegalContract(format, Country.CHILE);
            case FINANCIAL_REPORT    -> new FinancialReport(format, Country.CHILE);
            case DIGITAL_CERTIFICATE -> new DigitalCertificate(format, Country.CHILE);
            case TAX_DECLARATION     -> new TaxDeclaration(format, Country.CHILE);
        };
    }
}
