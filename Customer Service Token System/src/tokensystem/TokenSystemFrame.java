/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokensystem;

/**
 *
 * @author geeth
 */







/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * @author geeth
 */
public class TokenSystemFrame extends JFrame {
    // ඔයාගේ නම සහ Registration Number එක මෙතනට දාන්න
    private static final String STUDENT_NAME = "Geeth Gaurawa Prabhath Subhasinghe";
    private static final String REG_NUMBER = "SEU/IS/23/ICT/002";

    // Pure Black Theme Colors
    private static final Color BG_BLACK = Color.BLACK;
    private static final Color BG_ALT_ROW = new Color(18, 18, 18);
    private static final Color BORDER_COLOR = new Color(75, 85, 99);
    private static final Color TEXT_WHITE = Color.WHITE;
    private static final Color TEXT_MUTED = new Color(180, 180, 180);
    private static final Color ACCENT_GOLD = new Color(250, 204, 21);
    private static final Color ACCENT_CYAN = new Color(56, 189, 248);

    // Button Colors
    private static final Color BTN_BLUE = new Color(2, 132, 199);
    private static final Color BTN_GREEN = new Color(5, 150, 105);
    private static final Color BTN_INDIGO = new Color(79, 70, 229);
    private static final Color BTN_TEAL = new Color(13, 148, 136);
    private static final Color BTN_AMBER = new Color(217, 119, 6);
    private static final Color BTN_RED = new Color(220, 38, 38);

    // Font Families
    private static final String UI_FAMILY = resolveFontFamily(new String[]{"Segoe UI", "SansSerif"}, Font.SANS_SERIF);
    private static final String MONO_FAMILY = resolveFontFamily(new String[]{"Consolas", "Monospaced"}, Font.MONOSPACED);

    private final TokenQueueManager manager = new TokenQueueManager();

    private final JLabel lblServingToken = new JLabel("NONE", SwingConstants.CENTER);
    private final JLabel lblServingDetails = new JLabel("Waiting to serve next customer (FCFS)", SwingConstants.CENTER);

    private final JTextField txtCustomerName = new JTextField();
    private final JComboBox<String> cmbService = new JComboBox<>(new String[]{
        "General Inquiry",
        "Billing & Payments",
        "Account Opening",
        "Technical Support"
    });

    private final JLabel lblWaitingStat = new JLabel("0");
    private final JLabel lblServedStat = new JLabel("0");
    private final JLabel lblTotalStat = new JLabel("0");

    private final String[] columns = {"Queue #", "Token", "Customer Name", "Service", "Arrived"};
    private final DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable waitingTable = new JTable(tableModel);
    private final JTextArea txtActivityLog = new JTextArea(5, 30);

    public TokenSystemFrame() {
        setTitle("Customer Service Token System — Black Theme (FCFS)");
        setSize(1040, 660);
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(BG_BLACK);
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        root.add(createCurrentlyServingBanner(), BorderLayout.NORTH);
        root.add(createMainContent(), BorderLayout.CENTER);
        root.add(createFooter(), BorderLayout.SOUTH);

        styleComboBox();
        styleTable();
        logActivity("System initialized with Black background (FCFS Queue).");
        refreshUI();
    }

    private static String resolveFontFamily(String[] candidates, String fallback) {
        for (String name : candidates) {
            Font test = new Font(name, Font.PLAIN, 12);
            if (test.getFamily().equalsIgnoreCase(name)) {
                return name;
            }
        }
        return fallback;
    }

    private Font uiFont(int style, int size) {
        return new Font(UI_FAMILY, style, size);
    }

    private Font monoFont(int style, int size) {
        return new Font(MONO_FAMILY, style, size);
    }

    private void styleComboBox() {
        cmbService.setFont(uiFont(Font.BOLD, 13));
        cmbService.setBackground(BG_BLACK);
        cmbService.setForeground(TEXT_WHITE);
        cmbService.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        cmbService.setOpaque(true);

        cmbService.setUI(new BasicComboBoxUI() {
            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(BG_BLACK);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
                Object item = comboBox.getSelectedItem();
                g.setColor(BG_BLACK);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
                g.setColor(TEXT_WHITE);
                g.setFont(uiFont(Font.BOLD, 13));
                if (item != null) {
                    String text = item.toString();
                    int textY = bounds.y + ((bounds.height - g.getFontMetrics().getHeight()) / 2)
                            + g.getFontMetrics().getAscent();
                    g.drawString(text, bounds.x + 8, textY);
                }
            }

            @Override
            protected JButton createArrowButton() {
                JButton arrow = new BasicArrowButton(
                    BasicArrowButton.SOUTH,
                    BG_BLACK,
                    BG_BLACK,
                    TEXT_WHITE,
                    BORDER_COLOR
                );
                arrow.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
                return arrow;
            }

            @Override
            public void installUI(JComponent c) {
                super.installUI(c);
                c.setBackground(BG_BLACK);
                c.setForeground(TEXT_WHITE);
            }
        });

        cmbService.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel item = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                item.setFont(uiFont(isSelected ? Font.BOLD : Font.PLAIN, 13));
                item.setBorder(new EmptyBorder(6, 8, 6, 8));
                item.setOpaque(true);
                if (isSelected) {
                    item.setBackground(BTN_BLUE);
                    item.setForeground(TEXT_WHITE);
                } else {
                    item.setBackground(BG_BLACK);
                    item.setForeground(TEXT_WHITE);
                }
                return item;
            }
        });
    }

    private JPanel createCurrentlyServingBanner() {
        JPanel banner = new JPanel(new BorderLayout(6, 4));
        banner.setBackground(BG_BLACK);
        banner.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            new EmptyBorder(16, 20, 16, 20)
        ));

        JLabel lblTag = new JLabel("CURRENTLY SERVING TOKEN", SwingConstants.CENTER);
        lblTag.setFont(uiFont(Font.BOLD, 12));
        lblTag.setForeground(ACCENT_CYAN);

        lblServingToken.setFont(monoFont(Font.BOLD, 52));
        lblServingToken.setForeground(ACCENT_GOLD);

        lblServingDetails.setFont(uiFont(Font.PLAIN, 15));
        lblServingDetails.setForeground(TEXT_WHITE);

        banner.add(lblTag, BorderLayout.NORTH);
        banner.add(lblServingToken, BorderLayout.CENTER);
        banner.add(lblServingDetails, BorderLayout.SOUTH);

        return banner;
    }

    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout(12, 0));
        mainPanel.setBackground(BG_BLACK);

        mainPanel.add(createLeftPanel(), BorderLayout.WEST);
        mainPanel.add(createRightPanel(), BorderLayout.CENTER);

        return mainPanel;
    }

    private JPanel createLeftPanel() {
        JPanel left = new JPanel(new GridLayout(2, 1, 12, 12));
        left.setPreferredSize(new Dimension(370, 0));
        left.setBackground(BG_BLACK);

        // 1. Add Customer Card
        JPanel addCard = new JPanel(new GridLayout(4, 1, 8, 8));
        addCard.setBackground(BG_BLACK);
        addCard.setBorder(createCardBorder("Add Customer to Queue"));

        JLabel lblNameLabel = new JLabel("Customer Name:");
        lblNameLabel.setFont(uiFont(Font.PLAIN, 12));
        lblNameLabel.setForeground(TEXT_MUTED);

        JLabel lblServiceLabel = new JLabel("Service Category:");
        lblServiceLabel.setFont(uiFont(Font.BOLD, 12));
        lblServiceLabel.setForeground(TEXT_WHITE);

        txtCustomerName.setFont(uiFont(Font.PLAIN, 13));
        txtCustomerName.setBackground(BG_BLACK);
        txtCustomerName.setForeground(TEXT_WHITE);
        txtCustomerName.setCaretColor(TEXT_WHITE);
        txtCustomerName.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            new EmptyBorder(4, 8, 4, 8)
        ));
        txtCustomerName.addActionListener(e -> handleAddCustomer());

        JButton btnAddCustomer = createActionButton("Add Customer", BTN_BLUE, 14);
        btnAddCustomer.addActionListener(e -> handleAddCustomer());

        JPanel serviceRow = new JPanel(new BorderLayout(8, 0));
        serviceRow.setBackground(BG_BLACK);
        serviceRow.add(lblServiceLabel, BorderLayout.WEST);
        serviceRow.add(cmbService, BorderLayout.CENTER);

        addCard.add(lblNameLabel);
        addCard.add(txtCustomerName);
        addCard.add(serviceRow);
        addCard.add(btnAddCustomer);

        // 2. Serve Next & Queue Controls Card
        JPanel serveCard = new JPanel(new GridLayout(4, 1, 8, 8));
        serveCard.setBackground(BG_BLACK);
        serveCard.setBorder(createCardBorder("Service Counter (FCFS)"));

        JButton btnServeNext = createActionButton("Serve Next", BTN_GREEN, 14);
        btnServeNext.addActionListener(e -> handleServeNext());

        JPanel subRow = new JPanel(new GridLayout(1, 2, 8, 0));
        subRow.setBackground(BG_BLACK);

        JButton btnSkip = createActionButton("Skip Current", BTN_AMBER, 12);
        btnSkip.addActionListener(e -> handleSkip());

        JButton btnReset = createActionButton("Reset Queue", BTN_RED, 12);
        btnReset.addActionListener(e -> handleReset());

        subRow.add(btnSkip);
        subRow.add(btnReset);

        serveCard.add(btnServeNext);
        serveCard.add(subRow);
        serveCard.add(createStatsBar());

        left.add(addCard);
        left.add(serveCard);

        return left;
    }

    private Border createCardBorder(String title) {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                title,
                0,
                0,
                uiFont(Font.BOLD, 13),
                TEXT_WHITE
            ),
            new EmptyBorder(10, 12, 10, 12)
        );
    }

    private JPanel createStatsBar() {
        JPanel bar = new JPanel(new GridLayout(1, 3, 8, 0));
        bar.setBackground(BG_BLACK);
        bar.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        bar.add(createStat("Waiting", lblWaitingStat, ACCENT_CYAN));
        bar.add(createStat("Served", lblServedStat, new Color(52, 211, 153)));
        bar.add(createStat("Total Added", lblTotalStat, ACCENT_GOLD));

        return bar;
    }

    private JPanel createStat(String title, JLabel val, Color color) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG_BLACK);
        p.setBorder(new EmptyBorder(4, 4, 4, 4));

        JLabel t = new JLabel(title, SwingConstants.CENTER);
        t.setFont(uiFont(Font.PLAIN, 11));
        t.setForeground(TEXT_MUTED);

        val.setHorizontalAlignment(SwingConstants.CENTER);
        val.setFont(monoFont(Font.BOLD, 17));
        val.setForeground(color);

        p.add(t, BorderLayout.NORTH);
        p.add(val, BorderLayout.CENTER);
        return p;
    }

    private JPanel createRightPanel() {
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(BG_BLACK);

        // Waiting List Table Card
        JPanel tableCard = new JPanel(new BorderLayout(6, 8));
        tableCard.setBackground(BG_BLACK);
        tableCard.setBorder(createCardBorder("Waiting List (First-Come, First-Served Order)"));

        JScrollPane tableScroll = new JScrollPane(waitingTable);
        tableScroll.getViewport().setBackground(BG_BLACK);
        tableScroll.setBackground(BG_BLACK);
        tableScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        JPanel selectionActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        selectionActions.setBackground(BG_BLACK);

        JButton btnServeSelected = createActionButton("Serve Selected", BTN_INDIGO, 12);
        btnServeSelected.addActionListener(e -> handleServeSelected());

        JButton btnRemoveSelected = createActionButton("Remove Selected", BTN_RED, 12);
        btnRemoveSelected.addActionListener(e -> handleRemoveSelected());

        selectionActions.add(btnServeSelected);
        selectionActions.add(btnRemoveSelected);

        tableCard.add(tableScroll, BorderLayout.CENTER);
        tableCard.add(selectionActions, BorderLayout.SOUTH);

        // Activity Log Card
        JPanel logCard = new JPanel(new BorderLayout(4, 6));
        logCard.setBackground(BG_BLACK);
        logCard.setBorder(createCardBorder("Live Activity Log"));

        txtActivityLog.setEditable(false);
        txtActivityLog.setFont(monoFont(Font.PLAIN, 12));
        txtActivityLog.setBackground(BG_BLACK);
        txtActivityLog.setForeground(TEXT_WHITE);
        txtActivityLog.setCaretColor(TEXT_WHITE);
        txtActivityLog.setBorder(new EmptyBorder(6, 8, 6, 8));

        JScrollPane logScroll = new JScrollPane(txtActivityLog);
        logScroll.getViewport().setBackground(BG_BLACK);
        logScroll.setBackground(BG_BLACK);
        logScroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        JPanel logActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        logActions.setBackground(BG_BLACK);

        JButton btnExportLog = createActionButton("Export Log", BTN_TEAL, 12);
        btnExportLog.addActionListener(e -> handleExportLog());
        logActions.add(btnExportLog);

        logCard.add(logScroll, BorderLayout.CENTER);
        logCard.add(logActions, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tableCard, logCard);
        split.setResizeWeight(0.72);
        split.setBorder(null);
        split.setBackground(BG_BLACK);

        right.add(split, BorderLayout.CENTER);
        return right;
    }

    private void styleTable() {
        waitingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        waitingTable.setRowHeight(30);
        waitingTable.setFont(uiFont(Font.PLAIN, 13));
        waitingTable.setBackground(BG_BLACK);
        waitingTable.setForeground(TEXT_WHITE);
        waitingTable.setGridColor(BORDER_COLOR);
        waitingTable.setSelectionBackground(new Color(30, 64, 175));
        waitingTable.setSelectionForeground(TEXT_WHITE);

        JTableHeader header = waitingTable.getTableHeader();
        header.setFont(uiFont(Font.BOLD, 12));
        header.setBackground(BG_BLACK);
        header.setForeground(ACCENT_CYAN);
        header.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    setBackground(row % 2 == 0 ? BG_BLACK : BG_ALT_ROW);
                    setForeground(column == 1 ? ACCENT_GOLD : TEXT_WHITE);
                }
                setFont(column <= 1 || column == 4 ? monoFont(column == 1 ? Font.BOLD : Font.PLAIN, 12) : uiFont(Font.PLAIN, 13));
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return this;
            }
        };

        for (int i = 0; i < waitingTable.getColumnCount(); i++) {
            waitingTable.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setBackground(BG_BLACK);
        footer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            new EmptyBorder(8, 12, 8, 12)
        ));

        JLabel lblFooter = new JLabel("Developed by: " + STUDENT_NAME + "   |   Reg No: " + REG_NUMBER);
        lblFooter.setFont(uiFont(Font.BOLD, 12));
        lblFooter.setForeground(TEXT_WHITE);

        footer.add(lblFooter);
        return footer;
    }

    private JButton createActionButton(String text, Color bg, int fontSize) {
        JButton btn = new JButton(text);
        btn.setFont(uiFont(Font.BOLD, fontSize));
        btn.setBackground(bg);
        btn.setForeground(TEXT_WHITE);
        btn.setOpaque(true);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bg.brighter()),
            new EmptyBorder(8, 14, 8, 14)
        ));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(bg.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });

        return btn;
    }

    private void handleAddCustomer() {
        String name = txtCustomerName.getText();
        String service = (String) cmbService.getSelectedItem();

        Token added = manager.addCustomer(name, service);
        txtCustomerName.setText("");
        txtCustomerName.requestFocusInWindow();

        logActivity("Added " + added.getCode() + " (" + added.getCustomerName() + " - " + added.getServiceType() + ")");
        refreshUI();
    }

    private void handleServeNext() {
        Token previous = manager.getCurrentServingToken();
        if (previous != null) {
            logActivity("Completed serving " + previous.getCode() + " (" + previous.getCustomerName() + ")");
        }

        Token next = manager.serveNext();
        refreshUI();

        if (next != null) {
            logActivity("Now serving " + next.getCode() + " — " + next.getCustomerName() + " [" + next.getServiceType() + "]");
        } else {
            logActivity("No more customers waiting in queue.");
            JOptionPane.showMessageDialog(
                this,
                "Waiting queue is currently empty.",
                "Queue Empty",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void handleServeSelected() {
        int row = waitingTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer from the waiting list first.");
            return;
        }
        List<Token> waiting = manager.getWaitingTokens();
        if (row < waiting.size()) {
            Token chosen = waiting.get(row);
            manager.serveSpecificToken(chosen);
            logActivity("Manually called " + chosen.getCode() + " (" + chosen.getCustomerName() + ")");
            refreshUI();
        }
    }

    private void handleRemoveSelected() {
        int row = waitingTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer from the waiting list to remove.");
            return;
        }
        List<Token> waiting = manager.getWaitingTokens();
        if (row < waiting.size()) {
            Token chosen = waiting.get(row);
            manager.removeWaitingToken(chosen);
            logActivity("Removed " + chosen.getCode() + " (" + chosen.getCustomerName() + ") from waiting list.");
            refreshUI();
        }
    }

    private void handleSkip() {
        Token current = manager.getCurrentServingToken();
        if (current == null) {
            JOptionPane.showMessageDialog(this, "No active token is currently being served.");
            return;
        }
        logActivity("Skipped " + current.getCode() + " (" + current.getCustomerName() + ")");
        Token next = manager.skipCurrentToken();
        if (next != null) {
            logActivity("Now serving " + next.getCode() + " — " + next.getCustomerName());
        }
        refreshUI();
    }

    private void handleReset() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Clear waiting queue, reset serving token, and start from T-001?",
            "Confirm Reset",
            JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            manager.resetSystem();
            txtActivityLog.setText("");
            logActivity("Queue reset. Ready for new customers (starting at T-001).");
            refreshUI();
        }
    }

    private void handleExportLog() {
        String content = txtActivityLog.getText();
        if (content == null || content.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "There is no activity log content to export.",
                "Empty Log",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Activity Log");
        chooser.setSelectedFile(new File("token_activity_log_" + timestamp + ".txt"));
        chooser.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt)", "txt"));

        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File targetFile = chooser.getSelectedFile();
            if (!targetFile.getName().toLowerCase().endsWith(".txt")) {
                targetFile = new File(targetFile.getParentFile(), targetFile.getName() + ".txt");
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(targetFile))) {
                writer.write("Customer Service Token System — Activity Log");
                writer.newLine();
                writer.write("Developer: " + STUDENT_NAME + " | Reg No: " + REG_NUMBER);
                writer.newLine();
                writer.write("Exported at: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                writer.newLine();
                writer.write("------------------------------------------------------------");
                writer.newLine();
                writer.write(content);
                writer.flush();

                logActivity("Exported log to " + targetFile.getName());
                JOptionPane.showMessageDialog(
                    this,
                    "Activity log saved successfully to:\n" + targetFile.getAbsolutePath(),
                    "Export Successful",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Failed to save log file:\n" + ex.getMessage(),
                    "Export Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void logActivity(String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        txtActivityLog.append("[" + time + "] " + message + "\n");
        txtActivityLog.setCaretPosition(txtActivityLog.getDocument().getLength());
    }

    private void refreshUI() {
        Token serving = manager.getCurrentServingToken();
        if (serving != null) {
            lblServingToken.setText(serving.getCode());
            lblServingDetails.setText(
                serving.getCustomerName() + "  •  " + serving.getServiceType() + "  (Arrived: " + serving.getArrivalTime() + ")"
            );
        } else {
            lblServingToken.setText("NONE");
            lblServingDetails.setText("No token currently being served");
        }

        tableModel.setRowCount(0);
        List<Token> waiting = manager.getWaitingTokens();
        for (int i = 0; i < waiting.size(); i++) {
            Token t = waiting.get(i);
            tableModel.addRow(new Object[]{
                "#" + (i + 1),
                t.getCode(),
                t.getCustomerName(),
                t.getServiceType(),
                t.getArrivalTime()
            });
        }

        lblWaitingStat.setText(String.valueOf(manager.getWaitingCount()));
        lblServedStat.setText(String.valueOf(manager.getServedCount()));
        lblTotalStat.setText(String.valueOf(manager.getTotalAddedCount()));
    }
}