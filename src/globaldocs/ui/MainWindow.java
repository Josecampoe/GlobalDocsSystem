package globaldocs.ui;

import globaldocs.documents.Document;
import globaldocs.enums.Country;
import globaldocs.enums.DocumentFormat;
import globaldocs.enums.DocumentType;
import globaldocs.exceptions.DocumentProcessingException;
import globaldocs.factory.*;
import globaldocs.processor.BatchProcessor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MainWindow extends JFrame {

    // ─── Colores corporativos GlobalDocs ───
    private static final Color PRIMARY     = new Color(0, 82, 155);
    private static final Color SECONDARY   = new Color(0, 150, 136);
    private static final Color SUCCESS     = new Color(46, 125, 50);
    private static final Color ERROR       = new Color(183, 28, 28);
    private static final Color BACKGROUND  = new Color(240, 244, 248);
    private static final Color CARD        = Color.WHITE;
    private static final Color TEXT        = new Color(33, 37, 41);

    // ─── Componentes de la UI ───
    private JComboBox<String> countryComboBox;
    private JComboBox<String> documentTypeComboBox;
    private JComboBox<String> formatComboBox;
    private JTextArea logArea;
    private JLabel statusLabel;
    private JLabel totalLabel;
    private JLabel successLabel;
    private JLabel failedLabel;

    // ─── Lógica del sistema ───
    private final Map<String, DocumentFactory> factories;
    private final BatchProcessor batchProcessor;
    private int totalProcessed = 0;
    private int totalSuccess   = 0;
    private int totalFailed    = 0;

    public MainWindow() {
        factories = new HashMap<>();
        factories.put("🇨🇴 Colombia",  new ColombiaDocumentFactory());
        factories.put("🇲🇽 Mexico",    new MexicoDocumentFactory());
        factories.put("🇦🇷 Argentina", new ArgentinaDocumentFactory());
        factories.put("🇨🇱 Chile",     new ChileDocumentFactory());
        batchProcessor = new BatchProcessor();

        initializeWindow();
        buildUI();
    }

    // ─── Configuración de la ventana ───
    private void initializeWindow() {
        setTitle("GlobalDocs Solutions — Document Processing System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 700);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(10, 10));
    }

    // ─── Construcción de la UI ───
    private void buildUI() {
        add(buildHeader(),     BorderLayout.NORTH);
        add(buildCenter(),     BorderLayout.CENTER);
        add(buildStatusBar(),  BorderLayout.SOUTH);
    }

    // ─── Header ───
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY);
        header.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel title = new JLabel("🌎  GlobalDocs Solutions");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Document Processing System — Factory Method Pattern");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(180, 210, 255));

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);
        header.add(textPanel, BorderLayout.WEST);

        return header;
    }

    // ─── Panel central ───
    private JPanel buildCenter() {
        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(12, 16, 12, 16));

        center.add(buildLeftPanel(),  BorderLayout.WEST);
        center.add(buildLogPanel(),   BorderLayout.CENTER);
        center.add(buildStatsPanel(), BorderLayout.EAST);

        return center;
    }

    // ─── Panel izquierdo: controles ───
    private JPanel buildLeftPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230), 1),
                new EmptyBorder(16, 16, 16, 16)
        ));
        panel.setPreferredSize(new Dimension(240, 0));

        // Título del panel
        JLabel controlTitle = new JLabel("Document Configuration");
        controlTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        controlTitle.setForeground(PRIMARY);
        controlTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(controlTitle);
        panel.add(Box.createVerticalStrut(16));

        // País
        panel.add(buildLabel("🌍  Country"));
        panel.add(Box.createVerticalStrut(4));
        countryComboBox = buildComboBox(factories.keySet().toArray(new String[0]));
        panel.add(countryComboBox);
        panel.add(Box.createVerticalStrut(12));

        // Tipo de documento
        panel.add(buildLabel("📄  Document Type"));
        panel.add(Box.createVerticalStrut(4));
        String[] types = {
                "Electronic Invoice",
                "Legal Contract",
                "Financial Report",
                "Digital Certificate",
                "Tax Declaration"
        };
        documentTypeComboBox = buildComboBox(types);
        panel.add(documentTypeComboBox);
        panel.add(Box.createVerticalStrut(12));

        // Formato
        panel.add(buildLabel("💾  Format"));
        panel.add(Box.createVerticalStrut(4));
        String[] formats = {"PDF","DOC","DOCX","MD","CSV","TXT","XLSX"};
        formatComboBox = buildComboBox(formats);
        panel.add(formatComboBox);
        panel.add(Box.createVerticalStrut(20));

        // Botón procesar
        JButton processBtn = buildButton("▶  Process Document", PRIMARY);
        processBtn.addActionListener(e -> processSingleDocument());
        panel.add(processBtn);
        panel.add(Box.createVerticalStrut(8));

        // Botón lote
        JButton batchBtn = buildButton("📦  Run Batch Test", SECONDARY);
        batchBtn.addActionListener(e -> runBatchTest());
        panel.add(batchBtn);
        panel.add(Box.createVerticalStrut(8));

        // Botón limpiar
        JButton clearBtn = buildButton("🗑  Clear Log", new Color(100, 100, 100));
        clearBtn.addActionListener(e -> clearLog());
        panel.add(clearBtn);

        return panel;
    }

    // ─── Panel del log ───
    private JPanel buildLogPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230), 1),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel logTitle = new JLabel("📋  Processing Log");
        logTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        logTitle.setForeground(PRIMARY);
        logTitle.setBorder(new EmptyBorder(0, 0, 8, 0));

        logArea = new JTextArea();
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        logArea.setEditable(false);
        logArea.setBackground(new Color(18, 18, 18));
        logArea.setForeground(new Color(0, 255, 100));
        logArea.setCaretColor(Color.WHITE);
        logArea.setBorder(new EmptyBorder(8, 8, 8, 8));
        logArea.setText("  Welcome to GlobalDocs Solutions\n" +
                "  Select a country, document type and format\n" +
                "  then click 'Process Document' to start.\n\n" +
                "  Ready...\n");

        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBorder(null);

        panel.add(logTitle, BorderLayout.NORTH);
        panel.add(scroll,   BorderLayout.CENTER);

        return panel;
    }

    // ─── Panel de estadísticas ───
    private JPanel buildStatsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230), 1),
                new EmptyBorder(16, 16, 16, 16)
        ));
        panel.setPreferredSize(new Dimension(160, 0));

        JLabel statsTitle = new JLabel("📊 Statistics");
        statsTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statsTitle.setForeground(PRIMARY);
        statsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(statsTitle);
        panel.add(Box.createVerticalStrut(16));

        totalLabel   = buildStatCard("Total",   "0", TEXT);
        successLabel = buildStatCard("✅ Success", "0", SUCCESS);
        failedLabel  = buildStatCard("❌ Failed",  "0", ERROR);

        panel.add(totalLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(successLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(failedLabel);

        return panel;
    }

    // ─── Status bar ───
    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bar.setBackground(PRIMARY);
        bar.setBorder(new EmptyBorder(4, 16, 4, 16));

        statusLabel = new JLabel("🟢  System Ready");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(Color.WHITE);
        bar.add(statusLabel);

        return bar;
    }

    // ─── Lógica: procesar un documento ───
    private void processSingleDocument() {
        String countryKey  = (String) countryComboBox.getSelectedItem();
        String typeStr     = (String) documentTypeComboBox.getSelectedItem();
        String formatStr   = (String) formatComboBox.getSelectedItem();

        DocumentFactory factory = factories.get(countryKey);
        DocumentType    type    = getDocumentType(typeStr);
        DocumentFormat  format  = getDocumentFormat(formatStr);

        try {
            Document doc = factory.createDocument(type, format);
            logSuccess("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            logSuccess("  Processing: " + doc);
            logSuccess("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            logSuccess("[1/4] 📋 Validating document structure...");
            logSuccess("      Type   : " + type.getDisplayName());
            logSuccess("      Format : " + format.getExtension());
            logSuccess("      Country: " + factory.getCountry().getFlag()
                    + " " + factory.getCountry().getDisplayName());
            logSuccess("[2/4] 🌍 Verifying country regulations...");
            logSuccess("[3/4] 💾 Applying format " + format.getExtension() + "...");
            logSuccess("[4/4] ✅ Document processed successfully!");

            totalProcessed++;
            totalSuccess++;
            updateStats();
            setStatus("🟢  Document processed successfully", SUCCESS);

        } catch (DocumentProcessingException e) {
            logError("\n❌ PROCESSING FAILED");
            logError("   " + e.toString());
            totalProcessed++;
            totalFailed++;
            updateStats();
            setStatus("🔴  Error: " + e.getMessage(), ERROR);
        }
    }

    // ─── Lógica: batch test ───
    private void runBatchTest() {
        logInfo("\n\n╔══════════════════════════════════════╗");
        logInfo("║       RUNNING BATCH TEST             ║");
        logInfo("╚══════════════════════════════════════╝");

        Object[][] testCases = {
                {"🇨🇴 Colombia",  "Electronic Invoice",  "PDF"},
                {"🇨🇴 Colombia",  "Financial Report",    "PDF"},   // ❌ not allowed
                {"🇲🇽 Mexico",    "Tax Declaration",     "CSV"},
                {"🇲🇽 Mexico",    "Legal Contract",      "XLSX"},  // ❌ not allowed
                {"🇦🇷 Argentina", "Financial Report",    "XLSX"},
                {"🇦🇷 Argentina", "Electronic Invoice",  "PDF"},   // ❌ not allowed
                {"🇨🇱 Chile",     "Digital Certificate", "DOCX"},
                {"🇨🇱 Chile",     "Tax Declaration",     "TXT"},
        };

        int success = 0;
        int failed  = 0;

        for (Object[] tc : testCases) {
            String countryKey = (String) tc[0];
            String typeStr    = (String) tc[1];
            String formatStr  = (String) tc[2];

            DocumentFactory factory = factories.get(countryKey);
            DocumentType    type    = getDocumentType(typeStr);
            DocumentFormat  format  = getDocumentFormat(formatStr);

            try {
                factory.createDocument(type, format);
                logSuccess("  ✅ " + countryKey + " | " + typeStr + " | " + formatStr);
                success++;
            } catch (DocumentProcessingException e) {
                logError("  ❌ " + countryKey + " | " + typeStr + " | " + formatStr);
                logError("     → " + e.getMessage());
                failed++;
            }
        }

        logInfo("\n╔══════════════════════════════════════╗");
        logInfo("║           BATCH REPORT               ║");
        logInfo("║  Total   : " + String.format("%-26s", testCases.length) + "║");
        logInfo("║  Success : " + String.format("%-26s", success)          + "║");
        logInfo("║  Failed  : " + String.format("%-26s", failed)           + "║");
        logInfo("╚══════════════════════════════════════╝");

        totalProcessed += testCases.length;
        totalSuccess   += success;
        totalFailed    += failed;
        updateStats();
        setStatus("📦  Batch completed — " + success + " OK / " + failed + " failed", SECONDARY);
    }

    // ─── Helpers UI ───
    private void logSuccess(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void logError(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void logInfo(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void clearLog() {
        logArea.setText("  Log cleared. Ready...\n");
        setStatus("🟢  System Ready", PRIMARY);
    }

    private void updateStats() {
        totalLabel.setText("Total:       " + totalProcessed);
        successLabel.setText("✅ Success: " + totalSuccess);
        failedLabel.setText("❌ Failed:  " + totalFailed);
    }

    private void setStatus(String msg, Color color) {
        statusLabel.setText(msg);
        statusLabel.setForeground(Color.WHITE);
    }

    private JLabel buildStatCard(String label, String value, Color color) {
        JLabel lbl = new JLabel(label + ":  " + value);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(color);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JLabel buildLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(TEXT);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JComboBox<String> buildComboBox(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cb.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        cb.setAlignmentX(Component.LEFT_ALIGNMENT);
        return cb;
    }

    private JButton buildButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        return btn;
    }

    // ─── Mapeo de strings a enums ───
    private DocumentType getDocumentType(String type) {
        return switch (type) {
            case "Electronic Invoice"  -> DocumentType.ELECTRONIC_INVOICE;
            case "Legal Contract"      -> DocumentType.LEGAL_CONTRACT;
            case "Financial Report"    -> DocumentType.FINANCIAL_REPORT;
            case "Digital Certificate" -> DocumentType.DIGITAL_CERTIFICATE;
            case "Tax Declaration"     -> DocumentType.TAX_DECLARATION;
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }

    private DocumentFormat getDocumentFormat(String format) {
        return switch (format) {
            case "PDF"  -> DocumentFormat.PDF;
            case "DOC"  -> DocumentFormat.DOC;
            case "DOCX" -> DocumentFormat.DOCX;
            case "MD"   -> DocumentFormat.MD;
            case "CSV"  -> DocumentFormat.CSV;
            case "TXT"  -> DocumentFormat.TXT;
            case "XLSX" -> DocumentFormat.XLSX;
            default -> throw new IllegalArgumentException("Unknown format: " + format);
        };
    }
}