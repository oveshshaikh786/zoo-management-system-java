import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ZooUI extends JFrame {

    // Palette
    private static final Color BG          = new Color(18, 32, 18);
    private static final Color CARD        = new Color(28, 48, 28);
    private static final Color CARD_BORDER = new Color(50, 90, 50);
    private static final Color ACCENT      = new Color(80, 160, 80);
    private static final Color ACCENT_HOV  = new Color(100, 185, 100);
    private static final Color TEXT        = new Color(220, 240, 220);
    private static final Color TEXT_MUTED  = new Color(120, 160, 120);
    private static final Color TAB_OFF     = new Color(35, 60, 35);
    private static final Color LOG_BG      = new Color(12, 22, 12);
    private static final Color RESET_COL   = new Color(100, 60, 30);
    private static final Color RESET_HOV   = new Color(130, 80, 40);
    private static final Color INFO_COL    = new Color(35, 60, 80);
    private static final Color INFO_HOV    = new Color(50, 85, 110);

    // Animals
    private Tiger   tiger   = new Tiger();
    private Dolphin dolphin = new Dolphin();
    private Penguin penguin = new Penguin();

    private String activeAnimal = "Tiger";

    // Tab buttons
    private JButton tigerBtn, dolphinBtn, penguinBtn;

    // Form cards
    private JPanel    formCards;
    private CardLayout cardLayout;

    // Tiger fields
    private JTextField tigerAge, tigerHeight, tigerWeight, tigerStripes, tigerSpeed, tigerRoar;
    private JLabel     tigerSummary;

    // Dolphin fields
    private JTextField dolphinAge, dolphinHeight, dolphinWeight, dolphinColor, dolphinSpeed;
    private JLabel     dolphinSummary;

    // Penguin fields
    private JTextField penguinAge, penguinHeight, penguinWeight, penguinWalk, penguinSwim;
    private JCheckBox  penguinSwimmingCheck;
    private JLabel     penguinSummary;

    // Compare table
    private DefaultTableModel compareModel;

    // Log
    private JTextArea logArea;

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ZooUI().setVisible(true));
    }

    public ZooUI() {
        super("Zoo Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(560, 900);
        setMinimumSize(new Dimension(520, 800));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        root.add(buildHeader(),  BorderLayout.NORTH);
        root.add(buildCenter(),  BorderLayout.CENTER);
        root.add(buildFooter(),  BorderLayout.SOUTH);
        setContentPane(root);

        log("Welcome to Zoo Management System!");
        log("Select an animal tab, fill in properties and click Save.");
    }

    // ── Header ────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(CARD);
        p.setBorder(new MatteBorder(0, 0, 2, 0, CARD_BORDER));

        JLabel title = new JLabel("Zoo Management System", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(ACCENT);
        title.setBorder(new EmptyBorder(16, 0, 4, 0));

        JLabel sub = new JLabel("Manage your zoo animals", SwingConstants.CENTER);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(TEXT_MUTED);
        sub.setBorder(new EmptyBorder(0, 0, 12, 0));

        p.add(title, BorderLayout.CENTER);
        p.add(sub,   BorderLayout.SOUTH);
        return p;
    }

    // ── Centre ────────────────────────────────────────────────────────────
    private JPanel buildCenter() {
        JPanel p = new JPanel(new BorderLayout(0, 0));
        p.setBackground(BG);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setBackground(BG);
        top.setBorder(new EmptyBorder(16, 20, 12, 20));
        top.add(buildAnimalTabs(), BorderLayout.NORTH);
        top.add(buildFormArea(),   BorderLayout.CENTER);
        p.add(top, BorderLayout.NORTH);

        JPanel bottom = new JPanel(new BorderLayout(0, 10));
        bottom.setBackground(BG);
        bottom.setBorder(new EmptyBorder(0, 20, 8, 20));
        bottom.add(buildComparePanel(), BorderLayout.NORTH);
        bottom.add(buildLogPanel(),     BorderLayout.CENTER);
        p.add(bottom, BorderLayout.CENTER);

        return p;
    }

    // ── Animal tabs ───────────────────────────────────────────────────────
    private JPanel buildAnimalTabs() {
        JPanel p = new JPanel(new GridLayout(1, 3, 6, 0));
        p.setBackground(BG);

        tigerBtn   = tabButton("Tiger",   true);
        dolphinBtn = tabButton("Dolphin", false);
        penguinBtn = tabButton("Penguin", false);

        tigerBtn  .addActionListener(e -> switchAnimal("Tiger"));
        dolphinBtn.addActionListener(e -> switchAnimal("Dolphin"));
        penguinBtn.addActionListener(e -> switchAnimal("Penguin"));

        p.add(tigerBtn);
        p.add(dolphinBtn);
        p.add(penguinBtn);
        return p;
    }

    private JButton tabButton(String text, boolean active) {
        JButton b = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(active ? BG : TEXT_MUTED);
        b.setBackground(active ? ACCENT : TAB_OFF);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(0, 38));
        return b;
    }

    private void switchAnimal(String animal) {
        activeAnimal = animal;
        cardLayout.show(formCards, animal);
        tigerBtn  .setBackground(animal.equals("Tiger")   ? ACCENT : TAB_OFF);
        tigerBtn  .setForeground(animal.equals("Tiger")   ? BG : TEXT_MUTED);
        dolphinBtn.setBackground(animal.equals("Dolphin") ? ACCENT : TAB_OFF);
        dolphinBtn.setForeground(animal.equals("Dolphin") ? BG : TEXT_MUTED);
        penguinBtn.setBackground(animal.equals("Penguin") ? ACCENT : TAB_OFF);
        penguinBtn.setForeground(animal.equals("Penguin") ? BG : TEXT_MUTED);
    }

    // ── Form cards ────────────────────────────────────────────────────────
    private JPanel buildFormArea() {
        cardLayout = new CardLayout();
        formCards  = new JPanel(cardLayout);
        formCards.setBackground(BG);
        formCards.add(buildTigerForm(),   "Tiger");
        formCards.add(buildDolphinForm(), "Dolphin");
        formCards.add(buildPenguinForm(), "Penguin");
        return formCards;
    }

    // Tiger form
    private JPanel buildTigerForm() {
        JPanel card = card();
        card.add(sectionLabel("Tiger Properties"), gbc(0, 0, 4));

        tigerSummary = summaryLabel("No data saved yet.");
        card.add(tigerSummary, gbc(0, 1, 4));

        card.add(fieldLabel("Age"),      gbc(0, 2)); tigerAge     = field("e.g. 5");  card.add(tigerAge,     gbc(1, 2));
        card.add(fieldLabel("Height"),   gbc(2, 2)); tigerHeight  = field("cm");      card.add(tigerHeight,  gbc(3, 2));
        card.add(fieldLabel("Weight"),   gbc(0, 3)); tigerWeight  = field("kg");      card.add(tigerWeight,  gbc(1, 3));
        card.add(fieldLabel("Stripes"),  gbc(2, 3)); tigerStripes = field("e.g. 80"); card.add(tigerStripes, gbc(3, 3));
        card.add(fieldLabel("Speed"),    gbc(0, 4)); tigerSpeed   = field("km/h");    card.add(tigerSpeed,   gbc(1, 4));
        card.add(fieldLabel("Roar Lvl"), gbc(2, 4)); tigerRoar    = field("1-10");    card.add(tigerRoar,    gbc(3, 4));

        // Button rows
        card.add(buildTigerActionRow(),  gbcFull(0, 5, 4));
        card.add(buildTigerMgmtRow(),    gbcFull(0, 6, 4));
        return card;
    }

    private JPanel buildTigerActionRow() {
        JPanel p = buttonRow(3);
        p.add(actionBtn("Walk", ACCENT, ACCENT_HOV, e -> {
            log("Tiger: moving at speed " + tiger.getSpeed() + " km/h.");
            tiger.walking();
        }));
        p.add(actionBtn("Eat", ACCENT, ACCENT_HOV, e -> {
            tiger.eatingFood();
            tiger.eatingCompleted();
            log("Tiger: eating action performed.");
        }));
        p.add(actionBtn("Show Info", INFO_COL, INFO_HOV, e -> logTiger()));
        return p;
    }

    private JPanel buildTigerMgmtRow() {
        JPanel p = buttonRow(2);
        p.setBorder(new EmptyBorder(4, 0, 0, 0));
        p.add(actionBtn("Save", ACCENT, ACCENT_HOV, e -> saveTiger()));
        p.add(actionBtn("Reset", RESET_COL, RESET_HOV, e -> resetTiger()));
        return p;
    }

    private void saveTiger() {
        try {
            tiger.setAge(parseInt(tigerAge, "Age"));
            tiger.setHeight(parseInt(tigerHeight, "Height"));
            tiger.setWeight(parseInt(tigerWeight, "Weight"));
            tiger.setNumberOfStripes(parseInt(tigerStripes, "Stripes"));
            tiger.setSpeed(parseInt(tigerSpeed, "Speed"));
            tiger.setSoundLevelOfRoar(parseInt(tigerRoar, "Roar Level"));
            tigerSummary.setText("Age: " + tiger.getAge() +
                "  |  Weight: " + tiger.getWeight() + " kg" +
                "  |  Speed: " + tiger.getSpeed() + " km/h");
            log("Tiger properties saved.");
            refreshCompare();
        } catch (Exception ex) { logErr("Tiger save failed: " + ex.getMessage()); }
    }

    private void resetTiger() {
        tiger = new Tiger();
        tigerAge.setText(""); tigerHeight.setText(""); tigerWeight.setText("");
        tigerStripes.setText(""); tigerSpeed.setText(""); tigerRoar.setText("");
        tigerSummary.setText("No data saved yet.");
        refreshCompare();
        log("Tiger reset to defaults.");
    }

    private void logTiger() {
        log("--- Tiger Info ---");
        log("  Name    : " + tiger.getNameOfAnimal());
        log("  Age     : " + tiger.getAge());
        log("  Height  : " + tiger.getHeight() + " cm");
        log("  Weight  : " + tiger.getWeight() + " kg");
        log("  Stripes : " + tiger.getNumberOfStripes());
        log("  Speed   : " + tiger.getSpeed() + " km/h");
        log("  Roar    : " + tiger.getSoundLevelOfRoar());
        log("------------------");
    }

    // Dolphin form
    private JPanel buildDolphinForm() {
        JPanel card = card();
        card.add(sectionLabel("Dolphin Properties"), gbc(0, 0, 4));

        dolphinSummary = summaryLabel("No data saved yet.");
        card.add(dolphinSummary, gbc(0, 1, 4));

        card.add(fieldLabel("Age"),    gbc(0, 2)); dolphinAge    = field("e.g. 8");  card.add(dolphinAge,    gbc(1, 2));
        card.add(fieldLabel("Height"), gbc(2, 2)); dolphinHeight = field("cm");      card.add(dolphinHeight, gbc(3, 2));
        card.add(fieldLabel("Weight"), gbc(0, 3)); dolphinWeight = field("kg");      card.add(dolphinWeight, gbc(1, 3));
        card.add(fieldLabel("Color"),  gbc(2, 3)); dolphinColor  = field("e.g. grey"); card.add(dolphinColor,gbc(3, 3));
        card.add(fieldLabel("Speed"),  gbc(0, 4)); dolphinSpeed  = field("knots");   card.add(dolphinSpeed,  gbc(1, 4));

        card.add(buildDolphinActionRow(), gbcFull(0, 5, 4));
        card.add(buildDolphinMgmtRow(),   gbcFull(0, 6, 4));
        return card;
    }

    private JPanel buildDolphinActionRow() {
        JPanel p = buttonRow(3);
        p.add(actionBtn("Swim", ACCENT, ACCENT_HOV, e -> {
            dolphin.swimming();
            log("Dolphin: swimming action performed.");
        }));
        p.add(actionBtn("Eat", ACCENT, ACCENT_HOV, e -> {
            dolphin.eatingFood();
            dolphin.eatingCompleted();
            log("Dolphin: eating action performed.");
        }));
        p.add(actionBtn("Show Info", INFO_COL, INFO_HOV, e -> logDolphin()));
        return p;
    }

    private JPanel buildDolphinMgmtRow() {
        JPanel p = buttonRow(2);
        p.setBorder(new EmptyBorder(4, 0, 0, 0));
        p.add(actionBtn("Save",  ACCENT,    ACCENT_HOV, e -> saveDolphin()));
        p.add(actionBtn("Reset", RESET_COL, RESET_HOV,  e -> resetDolphin()));
        return p;
    }

    private void saveDolphin() {
        try {
            dolphin.setAge(parseInt(dolphinAge, "Age"));
            dolphin.setHeight(parseInt(dolphinHeight, "Height"));
            dolphin.setWeight(parseInt(dolphinWeight, "Weight"));
            dolphin.setColorOfDolphin(dolphinColor.getText().trim().isEmpty() ? "grey" : dolphinColor.getText().trim());
            dolphin.setSwimmingSpeed(parseInt(dolphinSpeed, "Speed"));
            dolphinSummary.setText("Age: " + dolphin.getAge() +
                "  |  Color: " + dolphin.getColorOfDolphin() +
                "  |  Speed: " + dolphin.getSwimmingSpeed() + " knots");
            log("Dolphin properties saved.");
            refreshCompare();
        } catch (Exception ex) { logErr("Dolphin save failed: " + ex.getMessage()); }
    }

    private void resetDolphin() {
        dolphin = new Dolphin();
        dolphinAge.setText(""); dolphinHeight.setText(""); dolphinWeight.setText("");
        dolphinColor.setText(""); dolphinSpeed.setText("");
        dolphinSummary.setText("No data saved yet.");
        refreshCompare();
        log("Dolphin reset to defaults.");
    }

    private void logDolphin() {
        log("--- Dolphin Info ---");
        log("  Name   : " + dolphin.getNameOfAnimal());
        log("  Age    : " + dolphin.getAge());
        log("  Height : " + dolphin.getHeight() + " cm");
        log("  Weight : " + dolphin.getWeight() + " kg");
        log("  Color  : " + dolphin.getColorOfDolphin());
        log("  Speed  : " + dolphin.getSwimmingSpeed() + " knots");
        log("--------------------");
    }

    // Penguin form
    private JPanel buildPenguinForm() {
        JPanel card = card();
        card.add(sectionLabel("Penguin Properties"), gbc(0, 0, 4));

        penguinSummary = summaryLabel("No data saved yet.");
        card.add(penguinSummary, gbc(0, 1, 4));

        card.add(fieldLabel("Age"),       gbc(0, 2)); penguinAge    = field("e.g. 3");   card.add(penguinAge,    gbc(1, 2));
        card.add(fieldLabel("Height"),    gbc(2, 2)); penguinHeight = field("cm");        card.add(penguinHeight, gbc(3, 2));
        card.add(fieldLabel("Weight"),    gbc(0, 3)); penguinWeight = field("kg");        card.add(penguinWeight, gbc(1, 3));
        card.add(fieldLabel("Walk Spd"),  gbc(2, 3)); penguinWalk   = field("km/h");      card.add(penguinWalk,   gbc(3, 3));
        card.add(fieldLabel("Swim Spd"),  gbc(0, 4)); penguinSwim   = field("km/h");      card.add(penguinSwim,   gbc(1, 4));

        card.add(fieldLabel("Swimming?"), gbc(2, 4));
        penguinSwimmingCheck = new JCheckBox();
        penguinSwimmingCheck.setOpaque(false);
        card.add(penguinSwimmingCheck, gbc(3, 4));

        card.add(buildPenguinActionRow(), gbcFull(0, 5, 4));
        card.add(buildPenguinMgmtRow(),   gbcFull(0, 6, 4));
        return card;
    }

    private JPanel buildPenguinActionRow() {
        JPanel p = buttonRow(3);
        p.add(actionBtn("Move", ACCENT, ACCENT_HOV, e -> {
            if (penguin.getIsSwimming()) penguin.swimming(); else penguin.walking();
            log("Penguin: movement action performed.");
        }));
        p.add(actionBtn("Eat", ACCENT, ACCENT_HOV, e -> {
            penguin.eatingFood();
            penguin.eatingCompleted();
            log("Penguin: eating action performed.");
        }));
        p.add(actionBtn("Show Info", INFO_COL, INFO_HOV, e -> logPenguin()));
        return p;
    }

    private JPanel buildPenguinMgmtRow() {
        JPanel p = buttonRow(2);
        p.setBorder(new EmptyBorder(4, 0, 0, 0));
        p.add(actionBtn("Save",  ACCENT,    ACCENT_HOV, e -> savePenguin()));
        p.add(actionBtn("Reset", RESET_COL, RESET_HOV,  e -> resetPenguin()));
        return p;
    }

    private void savePenguin() {
        try {
            penguin.setAge(parseInt(penguinAge, "Age"));
            penguin.setHeight(parseInt(penguinHeight, "Height"));
            penguin.setWeight(parseInt(penguinWeight, "Weight"));
            penguin.setWalkSpeed(parseDouble(penguinWalk, "Walk Speed"));
            penguin.setSwimSpeed(parseDouble(penguinSwim, "Swim Speed"));
            penguin.setIsSwimming(penguinSwimmingCheck.isSelected());
            penguinSummary.setText("Age: " + penguin.getAge() +
                "  |  Walk: " + penguin.getWalkSpeed() + " km/h" +
                "  |  " + (penguin.getIsSwimming() ? "Swimming" : "Walking"));
            log("Penguin properties saved.");
            refreshCompare();
        } catch (Exception ex) { logErr("Penguin save failed: " + ex.getMessage()); }
    }

    private void resetPenguin() {
        penguin = new Penguin();
        penguinAge.setText(""); penguinHeight.setText(""); penguinWeight.setText("");
        penguinWalk.setText(""); penguinSwim.setText("");
        penguinSwimmingCheck.setSelected(false);
        penguinSummary.setText("No data saved yet.");
        refreshCompare();
        log("Penguin reset to defaults.");
    }

    private void logPenguin() {
        log("--- Penguin Info ---");
        log("  Name       : " + penguin.getNameOfAnimal());
        log("  Age        : " + penguin.getAge());
        log("  Height     : " + penguin.getHeight() + " cm");
        log("  Weight     : " + penguin.getWeight() + " kg");
        log("  Walk Speed : " + penguin.getWalkSpeed() + " km/h");
        log("  Swim Speed : " + penguin.getSwimSpeed() + " km/h");
        log("  State      : " + (penguin.getIsSwimming() ? "Swimming" : "Walking"));
        log("--------------------");
    }

    // ── Compare panel ─────────────────────────────────────────────────────
    private JPanel buildComparePanel() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 6));
        wrapper.setBackground(BG);

        JLabel lbl = new JLabel("Animal Comparison");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(0, 0, 4, 0));
        wrapper.add(lbl, BorderLayout.NORTH);

        String[] cols = { "Property", "Tiger", "Dolphin", "Penguin" };
        compareModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        refreshCompare();

        JTable table = new JTable(compareModel);
        table.setBackground(CARD);
        table.setForeground(TEXT);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setRowHeight(22);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(45, 75, 45));
        table.setSelectionForeground(TEXT);
        table.setFillsViewportHeight(true);

        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(40, 70, 40));
        header.setForeground(ACCENT);
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setBorder(new MatteBorder(0, 0, 1, 0, CARD_BORDER));

        // Alternating row renderer
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean focus, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, focus, row, col);
                setBackground(sel ? new Color(45,75,45) : (row % 2 == 0 ? CARD : new Color(33,56,33)));
                setForeground(col == 0 ? TEXT_MUTED : TEXT);
                setFont(new Font("SansSerif", col == 0 ? Font.BOLD : Font.PLAIN, 12));
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return this;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(CARD_BORDER, 1));
        scroll.setPreferredSize(new Dimension(0, 130));
        scroll.getViewport().setBackground(CARD);
        wrapper.add(scroll, BorderLayout.CENTER);

        return wrapper;
    }

    private void refreshCompare() {
        if (compareModel == null) return;
        compareModel.setRowCount(0);
        compareModel.addRow(new Object[]{ "Age (yrs)",
            tiger.getAge(), dolphin.getAge(), penguin.getAge() });
        compareModel.addRow(new Object[]{ "Height (cm)",
            tiger.getHeight(), dolphin.getHeight(), penguin.getHeight() });
        compareModel.addRow(new Object[]{ "Weight (kg)",
            tiger.getWeight(), dolphin.getWeight(), penguin.getWeight() });
        compareModel.addRow(new Object[]{ "Speed",
            tiger.getSpeed() + " km/h",
            dolphin.getSwimmingSpeed() + " knots",
            penguin.getIsSwimming()
                ? penguin.getSwimSpeed() + " km/h (swim)"
                : penguin.getWalkSpeed() + " km/h (walk)" });
        compareModel.addRow(new Object[]{ "Special",
            tiger.getNumberOfStripes() + " stripes",
            dolphin.getColorOfDolphin() == null ? "-" : dolphin.getColorOfDolphin(),
            penguin.getIsSwimming() ? "Swimming" : "Walking" });
    }

    // ── Log panel ─────────────────────────────────────────────────────────
    private JPanel buildLogPanel() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 6));
        wrapper.setBackground(BG);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG);
        JLabel lbl = new JLabel("Activity Log");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(TEXT_MUTED);
        header.add(lbl, BorderLayout.WEST);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setFont(new Font("SansSerif", Font.PLAIN, 11));
        clearBtn.setForeground(TEXT_MUTED);
        clearBtn.setBackground(BG);
        clearBtn.setBorderPainted(false);
        clearBtn.setFocusPainted(false);
        clearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearBtn.addActionListener(e -> logArea.setText(""));
        header.add(clearBtn, BorderLayout.EAST);
        wrapper.add(header, BorderLayout.NORTH);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(LOG_BG);
        logArea.setForeground(TEXT);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        logArea.setLineWrap(true);

        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBorder(new LineBorder(CARD_BORDER, 1));
        scroll.setPreferredSize(new Dimension(0, 150));
        wrapper.add(scroll, BorderLayout.CENTER);

        return wrapper;
    }

    // ── Footer ────────────────────────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel p = new JPanel();
        p.setBackground(CARD);
        p.setBorder(new MatteBorder(1, 0, 0, 0, CARD_BORDER));
        JLabel lbl = new JLabel("Zoo Management System  -  Swing Edition");
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lbl.setForeground(TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(8, 0, 8, 0));
        p.add(lbl);
        return p;
    }

    // ── Log helpers ───────────────────────────────────────────────────────
    private void log(String msg) {
        String time = LocalTime.now().format(TIME_FMT);
        logArea.append("[" + time + "] " + msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void logErr(String msg) {
        log("ERROR: " + msg);
    }

    // ── Input helpers ─────────────────────────────────────────────────────
    private int parseInt(JTextField f, String name) {
        String v = f.getText().trim();
        // Treat placeholder text (stored as tooltip) as empty
        if (v.isEmpty() || v.equals(f.getToolTipText())) return 0;
        try {
            int n = Integer.parseInt(v);
            if (n < 0) throw new IllegalArgumentException(name + " cannot be negative.");
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be a whole number.");
        }
    }

    private double parseDouble(JTextField f, String name) {
        String v = f.getText().trim();
        // Treat placeholder text (stored as tooltip) as empty
        if (v.isEmpty() || v.equals(f.getToolTipText())) return 0.0;
        try {
            double d = Double.parseDouble(v);
            if (d < 0) throw new IllegalArgumentException(name + " cannot be negative.");
            return d;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be a number.");
        }
    }

    // ── UI helpers ────────────────────────────────────────────────────────
    private JPanel card() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(CARD_BORDER, 1, true),
            new EmptyBorder(16, 20, 16, 20)
        ));
        return p;
    }

    private JPanel buttonRow(int cols) {
        JPanel p = new JPanel(new GridLayout(1, cols, 6, 0));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(10, 0, 0, 0));
        return p;
    }

    private JButton actionBtn(String label, Color bg, Color hover, ActionListener action) {
        JButton btn = new JButton(label) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? hover : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setForeground(TEXT);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 36));
        btn.addActionListener(action);
        return btn;
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 15));
        l.setForeground(ACCENT);
        l.setBorder(new EmptyBorder(0, 0, 4, 0));
        return l;
    }

    private JLabel summaryLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.ITALIC, 11));
        l.setForeground(TEXT_MUTED);
        l.setBorder(new EmptyBorder(0, 0, 8, 0));
        return l;
    }

    private JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(TEXT_MUTED);
        return l;
    }

    private JTextField field(String placeholder) {
        JTextField tf = new JTextField();
        tf.setBackground(new Color(35, 60, 35));
        tf.setForeground(TEXT);
        tf.setCaretColor(TEXT);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tf.setToolTipText(placeholder);
        tf.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(CARD_BORDER, 1),
            new EmptyBorder(4, 8, 4, 8)
        ));
        // Show placeholder text when empty
        tf.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                if (tf.getText().equals(placeholder)) {
                    tf.setText("");
                    tf.setForeground(TEXT);
                }
            }
            @Override public void focusLost(FocusEvent e) {
                if (tf.getText().isEmpty()) {
                    tf.setForeground(TEXT_MUTED);
                    tf.setText(placeholder);
                }
            }
        });
        tf.setForeground(TEXT_MUTED);
        tf.setText(placeholder);
        return tf;
    }

    // GridBagConstraints — 4-column grid
    private GridBagConstraints gbc(int x, int y) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x; g.gridy = y;
        g.insets = new Insets(5, (x % 2 == 0) ? 0 : 8, 5, (x % 2 == 0) ? 8 : 0);
        g.anchor = GridBagConstraints.WEST;
        if (x % 2 == 1) { g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1; }
        return g;
    }

    private GridBagConstraints gbc(int x, int y, int width) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x; g.gridy = y; g.gridwidth = width;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(0, 0, 4, 0);
        return g;
    }

    private GridBagConstraints gbcFull(int x, int y, int width) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x; g.gridy = y; g.gridwidth = width;
        g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1;
        g.insets = new Insets(4, 0, 0, 0);
        return g;
    }
}
