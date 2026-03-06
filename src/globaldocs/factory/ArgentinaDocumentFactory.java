package globaldocs.factory;

import globaldocs.documents.*;
import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

import java.util.Arrays;
import java.util.List;

public class ArgentinaDocumentFactory extends DocumentFactory {

    @Override
    public Country getCountry() {
        return Country.ARGENTINA;
    }

    @Override
    protected List<DocumentType> getAllowedDocumentTypes() {
        return Arrays.asList(
                DocumentType.FINANCIAL_REPORT,
                DocumentType.DIGITAL_CERTIFICATE,
                DocumentType.LEGAL_CONTRACT
        );
    }

    @Override
    protected List<DocumentFormat> getAllowedFormats() {
        return Arrays.asList(
                DocumentFormat.PDF,
                DocumentFormat.XLSX,
                DocumentFormat.DOC
        );
    }

    @Override
    protected Document buildDocument(DocumentType type, DocumentFormat format) {
        return switch (type) {
            case FINANCIAL_REPORT    -> new FinancialReport(format, Country.ARGENTINA);
            case DIGITAL_CERTIFICATE -> new DigitalCertificate(format, Country.ARGENTINA);
            case LEGAL_CONTRACT      -> new LegalContract(format, Country.ARGENTINA);
            default -> throw new UnsupportedOperationException(
                    "Type not supported in Argentina: " + type.getDisplayName()
            );
        };
    }
}