package ui;

import util.UITheme;
import data.QuestionBank;
import model.Quiz;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.List;

/**
 * HomeScreen — Welcome screen. Player enters name, picks topic and question count.
 */
public class HomeScreen extends JFrame {

    private JTextField nameField;
    private JComboBox<String> topicBox;
    private JComboBox<Integer> countBox;
    private JButton startButton;

    public HomeScreen() {
        setTitle("QuizMaster Pro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(UITheme.WINDOW_WIDTH, UITheme.WINDOW_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);

        setContentPane(buildMainPanel());
        setVisible(true);
    }

    private JPanel buildMainPanel() {
        JPanel main = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Background gradient
                GradientPaint gp = new GradientPaint(0, 0, UITheme.BG_DARK,
                        0, getHeight(), new Color(10, 15, 35));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Decorative circles
                g2.setColor(new Color(99, 149, 255, 20));
                g2.fillOval(-80, -80, 300, 300);
                g2.setColor(new Color(150, 100, 255, 15));
                g2.fillOval(getWidth() - 150, getHeight() - 150, 300, 300);
            }
        };
        main.setOpaque(false);

        // ── Header ────────────────────────────────────────────
        JPanel header = buildHeader();
        main.add(header, BorderLayout.NORTH);

        // ── Center Card ───────────────────────────────────────
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.add(buildConfigCard());
        main.add(center, BorderLayout.CENTER);

        // ── Footer ────────────────────────────────────────────
        JLabel footer = new JLabel("QuizMaster Pro  •  Java Swing  •  Task 5", SwingConstants.CENTER);
        footer.setFont(UITheme.FONT_SMALL);
        footer.setForeground(new Color(80, 95, 140));
        footer.setBorder(new EmptyBorder(0, 0, 12, 0));
        footer.setOpaque(false);
        main.add(footer, BorderLayout.SOUTH);

        return main;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = UITheme.getHeaderGradient(getWidth());
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setPreferredSize(new Dimension(UITheme.WINDOW_WIDTH, 140));
        header.setOpaque(false);

        JLabel icon = new JLabel("🧠", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("QuizMaster Pro", SwingConstants.CENTER);
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Test your knowledge. Track your progress.", SwingConstants.CENTER);
        sub.setFont(UITheme.FONT_SUBTITLE);
        sub.setForeground(new Color(200, 210, 255, 200));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(Box.createVerticalStrut(16));
        header.add(icon);
        header.add(Box.createVerticalStrut(4));
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(sub);
        header.add(Box.createVerticalStrut(16));

        return header;
    }

    private JPanel buildConfigCard() {
        RoundedPanel card = new RoundedPanel(UITheme.CORNER_RADIUS, UITheme.BG_CARD);
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(480, 310));
        card.setBorder(new EmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridx = 0; gbc.weightx = 1.0;

        // Name field
        gbc.gridy = 0;
        card.add(makeLabel("👤  Your Name"), gbc);
        gbc.gridy = 1;
        nameField = makeTextField("Enter your name...");
        card.add(nameField, gbc);

        // Topic
        gbc.gridy = 2;
        card.add(makeLabel("📚  Select Topic"), gbc);
        gbc.gridy = 3;
        topicBox = new JComboBox<>(QuestionBank.getTopics());
        styleCombo(topicBox);
        card.add(topicBox, gbc);

        // Question count
        gbc.gridy = 4;
        card.add(makeLabel("❓  Number of Questions"), gbc);
        gbc.gridy = 5;
        countBox = new JComboBox<>(new Integer[]{5, 7, 10});
        styleCombo(countBox);
        card.add(countBox, gbc);

        // Start button
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 0, 0, 0);
        startButton = buildStartButton();
        card.add(startButton, gbc);

        return card;
    }

    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(UITheme.FONT_BODY);
        lbl.setForeground(UITheme.TEXT_SECONDARY);
        return lbl;
    }

    private JTextField makeTextField(String placeholder) {
        JTextField tf = new JTextField() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty()) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(UITheme.TEXT_SECONDARY);
                    g2.setFont(getFont());
                    g2.drawString(placeholder, getInsets().left, g2.getFontMetrics().getAscent() + getInsets().top);
                }
            }
        };
        tf.setFont(UITheme.FONT_BODY);
        tf.setBackground(UITheme.OPTION_DEFAULT);
        tf.setForeground(UITheme.TEXT_PRIMARY);
        tf.setCaretColor(UITheme.ACCENT_BLUE);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1, true),
                new EmptyBorder(8, 14, 8, 14)
        ));
        tf.setOpaque(true);
        return tf;
    }

    private <T> void styleCombo(JComboBox<T> box) {
        box.setFont(UITheme.FONT_BODY);
        box.setBackground(UITheme.OPTION_DEFAULT);
        box.setForeground(UITheme.TEXT_PRIMARY);
        box.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1, true));
        box.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(isSelected ? UITheme.ACCENT_BLUE : UITheme.OPTION_DEFAULT);
                setForeground(UITheme.TEXT_PRIMARY);
                setBorder(new EmptyBorder(6, 10, 6, 10));
                return this;
            }
        });
    }

    private JButton buildStartButton() {
        JButton btn = new JButton("START QUIZ  →") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = UITheme.getHeaderGradient(getWidth());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(UITheme.FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(200, 46));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setFont(new Font("Segoe UI", Font.BOLD, 15)); }
            @Override public void mouseExited(MouseEvent e)  { btn.setFont(UITheme.FONT_BUTTON); }
        });

        btn.addActionListener(e -> startQuiz());
        return btn;
    }

    private void startQuiz() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            shakeField(nameField);
            JOptionPane.showMessageDialog(this, "Please enter your name!", "Missing Name",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String topic = (String) topicBox.getSelectedItem();
        int count    = (Integer) countBox.getSelectedItem();

        List<model.Question> questions = QuestionBank.getQuestions(topic, count);
        Quiz quiz = new Quiz(questions, name, topic);

        dispose();
        new QuizScreen(quiz);
    }

    private void shakeField(JTextField field) {
        int x = field.getLocation().x;
        Timer t = new Timer(30, null);
        int[] step = {0};
        t.addActionListener(e -> {
            int offset = (step[0] % 2 == 0) ? 6 : -6;
            field.setLocation(x + offset, field.getLocation().y);
            if (++step[0] > 8) { field.setLocation(x, field.getLocation().y); t.stop(); }
        });
        t.start();
    }

    // ── Inner: Rounded Panel ──────────────────────────────────
    static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color bg;
        public RoundedPanel(int radius, Color bg) {
            this.radius = radius; this.bg = bg;
            setOpaque(false);
        }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.setColor(UITheme.BORDER_COLOR);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
