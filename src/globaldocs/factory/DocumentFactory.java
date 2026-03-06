package globaldocs.factory;

import globaldocs.documents.Document;
import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;
import globaldocs.exceptions.InvalidFormatException;
import globaldocs.exceptions.UnsupportedDocumentTypeException;

import java.util.List;

public abstract class DocumentFactory {

    // ─── El método Factory Method ───
    public final Document createDocument(DocumentType type, DocumentFormat format) {
        validateDocumentType(type, format);
        validateDocumentFormat(type, format);
        return buildDocument(type, format);
    }

    // ─── Cada fábrica por país construye el documento ───
    protected abstract Document buildDocument(DocumentType type, DocumentFormat format);

    // ─── Cada fábrica por país define sus tipos permitidos ───
    protected abstract List<DocumentType> getAllowedDocumentTypes();

    // ─── Cada fábrica por país define sus formatos permitidos ───
    protected abstract List<DocumentFormat> getAllowedFormats();

    // ─── Cada fábrica sabe a qué país pertenece ───
    public abstract Country getCountry();

    // ─── Validaciones ───
    private void validateDocumentType(DocumentType type, DocumentFormat format) {
        if (!getAllowedDocumentTypes().contains(type)) {
            throw new UnsupportedDocumentTypeException(
                    getCountry().getDisplayName(),
                    type.getDisplayName(),
                    format.getExtension()
            );
        }
    }

    private void validateDocumentFormat(DocumentType type, DocumentFormat format) {
        if (!getAllowedFormats().contains(format)) {
            throw new InvalidFormatException(
                    getCountry().getDisplayName(),
                    type.getDisplayName(),
                    format.getExtension()
            );
        }
    }
}
