package globaldocs.factory;

import globaldocs.documents.*;
import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

import java.util.Arrays;
import java.util.List;

public class MexicoDocumentFactory extends DocumentFactory {

    @Override
    public Country getCountry() {
        return Country.MEXICO;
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
                DocumentFormat.CSV,
                DocumentFormat.DOCX
        );
    }

    @Override
    protected Document buildDocument(DocumentType type, DocumentFormat format) {
        return switch (type) {
            case ELECTRONIC_INVOICE  -> new ElectronicInvoice(format, Country.MEXICO);
            case LEGAL_CONTRACT      -> new LegalContract(format, Country.MEXICO);
            case FINANCIAL_REPORT    -> new FinancialReport(format, Country.MEXICO);
            case DIGITAL_CERTIFICATE -> new DigitalCertificate(format, Country.MEXICO);
            case TAX_DECLARATION     -> new TaxDeclaration(format, Country.MEXICO);
        };
    }
}