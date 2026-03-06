package globaldocs.processor;

import globaldocs.documents.Document;
import globaldocs.exceptions.DocumentProcessingException;

import java.util.ArrayList;
import java.util.List;

public class BatchProcessor {

    private final List<Document> documents;
    private final List<Document> successfulDocuments;
    private final List<String> failedDocuments;

    public BatchProcessor() {
        this.documents = new ArrayList<>();
        this.successfulDocuments = new ArrayList<>();
        this.failedDocuments = new ArrayList<>();
    }

    // ─── Agregar documento al lote ───
    public void addDocument(Document document) {
        documents.add(document);
    }

    // ─── Procesar todos los documentos del lote ───
    public void processAll() {
        if (documents.isEmpty()) {
            System.out.println("⚠️  No documents in batch.");
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         STARTING BATCH PROCESSING        ║");
        System.out.println("║         Total documents: " + String.format("%-17s", documents.size()) + "║");
        System.out.println("╚══════════════════════════════════════════╝");

        for (Document document : documents) {
            try {
                document.process();
                successfulDocuments.add(document);
            } catch (DocumentProcessingException e) {
                failedDocuments.add(document.toString() + "\n      " + e.toString());
            }
        }

        printFinalReport();
    }

    // ─── Reporte final ───
    private void printFinalReport() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║            BATCH PROCESSING REPORT       ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  Total processed  : " + String.format("%-22s", documents.size()) + "║");
        System.out.println("║  ✅ Successful    : " + String.format("%-22s", successfulDocuments.size()) + "║");
        System.out.println("║  ❌ Failed        : " + String.format("%-22s", failedDocuments.size()) + "║");
        System.out.println("╠══════════════════════════════════════════╣");

        if (!successfulDocuments.isEmpty()) {
            System.out.println("║  SUCCESSFUL DOCUMENTS:                   ║");
            for (Document doc : successfulDocuments) {
                System.out.println("║  ✅ " + String.format("%-38s", doc.toString()) + "║");
            }
        }

        if (!failedDocuments.isEmpty()) {
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  FAILED DOCUMENTS:                       ║");
            for (String error : failedDocuments) {
                System.out.println("║  ❌ " + String.format("%-38s", error) + "║");
            }
        }

        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ─── Getters para la UI ───
    public List<Document> getSuccessfulDocuments() { return successfulDocuments; }
    public List<String> getFailedDocuments() { return failedDocuments; }
    public int getTotalDocuments() { return documents.size(); }

    // ─── Limpiar lote para nuevo procesamiento ───
    public void clearBatch() {
        documents.clear();
        successfulDocuments.clear();
        failedDocuments.clear();
    }
}
