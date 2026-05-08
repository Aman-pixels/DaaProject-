package ui;

import algorithms.*;
import utils.FileHandler;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.File;
import java.util.Map;

public class MainFrame extends JFrame {

    private JTextArea inputArea;
    private JTextArea outputArea;
    private JTextArea logArea;
    private JComboBox<String> algoSelector;
    private JLabel statsLabel;
    private String currentFilePath = "";

    // Dark Theme Colors
    private final Color BG_COLOR = new Color(30, 30, 30);
    private final Color FG_COLOR = new Color(212, 212, 212);
    private final Color ACCENT_COLOR = new Color(0, 122, 204);
    private final Color PANEL_BG = new Color(37, 37, 38);
    private final Color HEADER_BG = new Color(45, 45, 48);

    public MainFrame() {
        setTitle("Enhanced Adaptive Huffman Compression System");
        setSize(1050, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setupUI();
    }

    private void setupUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(HEADER_BG);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        JLabel titleLabel = new JLabel("Adaptive Huffman Compression Studio");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Hybrid Encoding & Optimization");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(150, 150, 150));
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(subtitleLabel, BorderLayout.SOUTH);

        // Top Panel: Controls
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        topPanel.setBackground(PANEL_BG);
        topPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JButton uploadBtn = createButton("📂 Upload File");
        JButton compressBtn = createButton("🗜️ Compress");
        JButton decompressBtn = createButton("🔓 Decompress");
        
        String[] algorithms = {
            "Standard Huffman", 
            "Adaptive Huffman", 
            "RLE + Huffman", 
            "Grouped Huffman (Pair)", 
            "Grouped Huffman (Triple)"
        };
        algoSelector = new JComboBox<>(algorithms);
        algoSelector.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        algoSelector.setPreferredSize(new Dimension(200, 35));

        JLabel algoLabel = new JLabel("Algorithm:");
        algoLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        algoLabel.setForeground(FG_COLOR);

        topPanel.add(uploadBtn);
        topPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        topPanel.add(algoLabel);
        topPanel.add(algoSelector);
        topPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        topPanel.add(compressBtn);
        topPanel.add(decompressBtn);

        // Wrap Header and Controls
        JPanel topContainer = new JPanel(new BorderLayout(0, 10));
        topContainer.setBackground(BG_COLOR);
        topContainer.add(headerPanel, BorderLayout.NORTH);
        topContainer.add(topPanel, BorderLayout.CENTER);

        // Center Panel: Text Areas
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.setBackground(BG_COLOR);

        inputArea = createTextArea("Input Data / File Content");
        outputArea = createTextArea("Output Data / Compressed Bits");

        centerPanel.add(new JScrollPane(inputArea));
        centerPanel.add(new JScrollPane(outputArea));

        // Bottom Panel: Stats and Logs
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(BG_COLOR);
        
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statsPanel.setBackground(HEADER_BG);
        statsPanel.setBorder(new EmptyBorder(10, 15, 10, 15));
        
        statsLabel = new JLabel("Status: Ready to compress...");
        statsLabel.setForeground(new Color(100, 210, 255));
        statsLabel.setFont(new Font("Consolas", Font.BOLD, 15));
        statsPanel.add(statsLabel);

        logArea = createTextArea("Execution Logs & Tree Visualization");
        logArea.setRows(7);

        bottomPanel.add(statsPanel, BorderLayout.NORTH);
        bottomPanel.add(new JScrollPane(logArea), BorderLayout.CENTER);

        // Add to main frame
        mainPanel.add(topContainer, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Event Listeners
        uploadBtn.addActionListener(e -> handleUpload());
        compressBtn.addActionListener(e -> handleCompress());
        decompressBtn.addActionListener(e -> handleDecompress());
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(140, 40));
        return btn;
    }

    private JTextArea createTextArea(String title) {
        JTextArea area = new JTextArea();
        area.setBackground(new Color(40, 40, 42)); // Slightly lighter than pure BG
        area.setForeground(FG_COLOR);
        area.setFont(new Font("Consolas", Font.PLAIN, 15));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setMargin(new Insets(10, 10, 10, 10));
        
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 75), 1), 
            " " + title + " "
        );
        border.setTitleColor(new Color(180, 180, 180));
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 13));
        
        area.setBorder(BorderFactory.createCompoundBorder(border, new EmptyBorder(5, 5, 5, 5)));
        return area;
    }

    private void handleUpload() {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            currentFilePath = file.getAbsolutePath();
            try {
                String content = FileHandler.readFile(currentFilePath);
                inputArea.setText(content);
                log("File loaded successfully: " + file.getName() + " (" + content.length() + " chars)");
            } catch (Exception ex) {
                log("Error reading file: " + ex.getMessage());
            }
        }
    }

    private void handleCompress() {
        String data = inputArea.getText();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Input is empty!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CompressionAlgorithm algo = getSelectedAlgorithm();
        
        long startTime = System.nanoTime();
        String compressed = algo.compress(data);
        long endTime = System.nanoTime();

        outputArea.setText(compressed);
        
        int originalBits = data.length() * 8; // Assuming 8-bit characters
        int compressedBits = compressed.length();
        double ratio = (double) compressedBits / originalBits * 100;

        statsLabel.setText(String.format("🚀 Compression Ratio: %.2f%%   |   📦 Original: %d bits   |   🗜️ Compressed: %d bits   |   ⏱️ Time: %.2f ms",
                ratio, originalBits, compressedBits, (endTime - startTime) / 1000000.0));

        log("▶ Compression Successful using [" + algo.getName() + "]");
        log("-----------------------------------------------------");
        log("Dictionary Map:");
        for (Map.Entry<String, String> entry : algo.getCodes().entrySet()) {
            String safeKey = entry.getKey().replace("\n", "\\n").replace("\r", "\\r");
            log("  " + safeKey + " -> " + entry.getValue());
        }
        log("-----------------------------------------------------\n");
    }

    private void handleDecompress() {
        String data = outputArea.getText();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No compressed data found!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CompressionAlgorithm algo = getSelectedAlgorithm();
        
        long startTime = System.nanoTime();
        String decompressed = algo.decompress(data);
        long endTime = System.nanoTime();

        inputArea.setText(decompressed);
        log("▶ Decompression Successful");
        log("⏱️ Time taken: " + String.format("%.2f", (endTime - startTime) / 1000000.0) + " ms\n");
    }

    private CompressionAlgorithm getSelectedAlgorithm() {
        int index = algoSelector.getSelectedIndex();
        switch (index) {
            case 0: return new StandardHuffman();
            case 1: return new AdaptiveHuffman();
            case 2: return new RLEHuffman();
            case 3: return new GroupedHuffman(2);
            case 4: return new GroupedHuffman(3);
            default: return new StandardHuffman();
        }
    }

    private void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
}
