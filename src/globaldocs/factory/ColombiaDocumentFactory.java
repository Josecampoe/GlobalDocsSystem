package globaldocs.factory;

import globaldocs.documents.Document;
import globaldocs.documents.ElectronicInvoice;
import globaldocs.documents.LegalContract;
import globaldocs.documents.TaxDeclaration;
import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;

import java.util.Arrays;
import java.util.List;

public class ColombiaDocumentFactory extends DocumentFactory {

    @Override
    public Country getCountry() {
        return Country.COLOMBIA;
    }

    @Override
    protected List<DocumentType> getAllowedDocumentTypes() {
        return Arrays.asList(
                DocumentType.ELECTRONIC_INVOICE,
                DocumentType.LEGAL_CONTRACT,
                DocumentType.TAX_DECLARATION
        );
    }

    @Override
    protected List<DocumentFormat> getAllowedFormats() {
        return Arrays.asList(
                DocumentFormat.PDF,
                DocumentFormat.DOCX,
                DocumentFormat.CSV
        );
    }

    @Override
    protected Document buildDocument(DocumentType type, DocumentFormat format) {
        return switch (type) {
            case ELECTRONIC_INVOICE -> new ElectronicInvoice(format, Country.COLOMBIA);
            case LEGAL_CONTRACT     -> new LegalContract(format, Country.COLOMBIA);
            case TAX_DECLARATION    -> new TaxDeclaration(format, Country.COLOMBIA);
            default -> throw new UnsupportedOperationException(
                    "Type not supported in Colombia: " + type.getDisplayName()
            );
        };
    }
}