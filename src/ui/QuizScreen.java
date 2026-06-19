package ui;

import model.Question;
import model.Quiz;
import util.UITheme;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * QuizScreen — Main quiz gameplay screen.
 * Shows question, 4 options, timer per question, progress bar.
 */
public class QuizScreen extends JFrame {

    private final Quiz quiz;

    // UI components
    private JLabel  questionNumLabel;
    private JLabel  categoryLabel;
    private JLabel  questionLabel;
    private JButton[] optionButtons;
    private JButton nextButton;
    private JLabel  timerLabel;
    private JProgressBar progressBar;
    private JLabel  scoreLabel;

    // State
    private int     selectedOption  = -1;
    private boolean answered        = false;
    private Timer   countdownTimer;
    private int     secondsLeft     = 20;

    public QuizScreen(Quiz quiz) {
        this.quiz = quiz;
        quiz.start();

        setTitle("QuizMaster Pro — " + quiz.getTopic());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(UITheme.WINDOW_WIDTH, UITheme.WINDOW_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);

        buildUI();
        loadQuestion();
        setVisible(true);
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0)) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, UITheme.BG_DARK,
                        0, getHeight(), new Color(10, 15, 35));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        root.setOpaque(false);

        root.add(buildTopBar(),      BorderLayout.NORTH);
        root.add(buildCenterPanel(), BorderLayout.CENTER);
        root.add(buildBottomBar(),   BorderLayout.SOUTH);

        setContentPane(root);
    }

    // ── Top Bar ──────────────────────────────────────────────
    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = UITheme.getHeaderGradient(getWidth());
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bar.setOpaque(false);
        bar.setPreferredSize(new Dimension(UITheme.WINDOW_WIDTH, 70));
        bar.setBorder(new EmptyBorder(10, 24, 10, 24));

        // Left: category + question count
        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        categoryLabel = new JLabel(quiz.getTopic());
        categoryLabel.setFont(UITheme.FONT_SMALL);
        categoryLabel.setForeground(new Color(200, 210, 255, 200));
        questionNumLabel = new JLabel("Question 1 of " + quiz.getTotalQuestions());
        questionNumLabel.setFont(UITheme.FONT_HEADING);
        questionNumLabel.setForeground(Color.WHITE);
        left.add(categoryLabel);
        left.add(questionNumLabel);

        // Right: timer + score
        JPanel right = new JPanel(new GridLayout(2, 1));
        right.setOpaque(false);
        timerLabel = new JLabel("⏱  20s", SwingConstants.RIGHT);
        timerLabel.setFont(UITheme.FONT_HEADING);
        timerLabel.setForeground(Color.WHITE);
        scoreLabel = new JLabel("Score: 0", SwingConstants.RIGHT);
        scoreLabel.setFont(UITheme.FONT_SMALL);
        scoreLabel.setForeground(new Color(200, 210, 255, 200));
        right.add(timerLabel);
        right.add(scoreLabel);

        bar.add(left,  BorderLayout.WEST);
        bar.add(right, BorderLayout.EAST);

        // Progress bar row
        JPanel barWrapper = new JPanel(new BorderLayout());
        barWrapper.setOpaque(false);
        progressBar = new JProgressBar(0, quiz.getTotalQuestions());
        progressBar.setValue(1);
        progressBar.setPreferredSize(new Dimension(UITheme.WINDOW_WIDTH, 5));
        progressBar.setForeground(UITheme.ACCENT_GREEN);
        progressBar.setBackground(new Color(255, 255, 255, 40));
        progressBar.setBorderPainted(false);
        barWrapper.add(progressBar, BorderLayout.SOUTH);

        JPanel topFull = new JPanel(new BorderLayout());
        topFull.setOpaque(false);
        topFull.add(bar, BorderLayout.CENTER);
        topFull.add(barWrapper, BorderLayout.SOUTH);
        return topFull;
    }

    // ── Center: Question + Options ───────────────────────────
    private JPanel buildCenterPanel() {
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(20, 40, 10, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        // ── Question box ─────────────────────────────────────
        HomeScreen.RoundedPanel qCard = new HomeScreen.RoundedPanel(14, UITheme.BG_CARD);
        qCard.setLayout(new BorderLayout());
        qCard.setBorder(new EmptyBorder(20, 24, 20, 24));
        qCard.setPreferredSize(new Dimension(700, 100));

        questionLabel = new JLabel("<html><body style='width:600px'>Loading...</body></html>");
        questionLabel.setFont(UITheme.FONT_QUESTION);
        questionLabel.setForeground(UITheme.TEXT_PRIMARY);
        qCard.add(questionLabel, BorderLayout.CENTER);

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 14, 0);
        center.add(qCard, gbc);

        // ── Options ──────────────────────────────────────────
        optionButtons = new JButton[4];
        String[] labels = {"A", "B", "C", "D"};
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            JButton btn = buildOptionButton(labels[i]);
            optionButtons[i] = btn;
            btn.addActionListener(e -> selectOption(idx));

            gbc.gridy = i + 1;
            gbc.insets = new Insets(0, 0, 8, 0);
            center.add(btn, gbc);
        }

        return center;
    }

    private JButton buildOptionButton(String prefix) {
        JButton btn = new JButton() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(UITheme.BORDER_COLOR);
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFont(UITheme.FONT_OPTION);
        btn.setForeground(UITheme.TEXT_PRIMARY);
        btn.setBackground(UITheme.OPTION_DEFAULT);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(14, 18, 14, 18));
        btn.setPreferredSize(new Dimension(700, 54));

        btn.addMouseListener(new MouseAdapter() {
            Color orig;
            @Override public void mouseEntered(MouseEvent e) {
                if (!answered) { orig = btn.getBackground(); btn.setBackground(UITheme.BG_CARD_HOVER); }
            }
            @Override public void mouseExited(MouseEvent e) {
                if (!answered && orig != null) btn.setBackground(orig);
            }
        });

        return btn;
    }

    // ── Bottom Bar: Next Button ──────────────────────────────
    private JPanel buildBottomBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 30, 14));
        bar.setOpaque(false);

        nextButton = new JButton("Next Question  →") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = UITheme.getHeaderGradient(getWidth());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        nextButton.setFont(UITheme.FONT_BUTTON);
        nextButton.setForeground(Color.WHITE);
        nextButton.setPreferredSize(new Dimension(200, 44));
        nextButton.setContentAreaFilled(false);
        nextButton.setBorderPainted(false);
        nextButton.setFocusPainted(false);
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.setEnabled(false);
        nextButton.setVisible(false);
        nextButton.addActionListener(e -> moveNext());

        bar.add(nextButton);
        return bar;
    }

    // ── Load Question ────────────────────────────────────────
    private void loadQuestion() {
        Question q = quiz.getCurrentQuestion();
        int current = quiz.getCurrentIndex() + 1;
        int total   = quiz.getTotalQuestions();

        // Reset state
        selectedOption = -1;
        answered = false;
        secondsLeft = 20;

        // Update labels
        questionNumLabel.setText("Question " + current + " of " + total);
        progressBar.setValue(current);
        scoreLabel.setText("Score: " + quiz.getScore());
        questionLabel.setText("<html><body style='width:620px'>" + current + ". " + q.getQuestionText() + "</body></html>");

        // Update option buttons
        String[] options = q.getOptions();
        String[] prefixes = {"A", "B", "C", "D"};
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText("  " + prefixes[i] + ".   " + options[i]);
            optionButtons[i].setBackground(UITheme.OPTION_DEFAULT);
            optionButtons[i].setEnabled(true);
        }

        // Next button label
        if (quiz.isLastQuestion()) nextButton.setText("Finish Quiz  ✓");
        else nextButton.setText("Next Question  →");
        nextButton.setVisible(false);
        nextButton.setEnabled(false);

        startCountdown();
    }

    private void startCountdown() {
        if (countdownTimer != null) countdownTimer.stop();
        secondsLeft = 20;
        updateTimerLabel();

        countdownTimer = new Timer(1000, e -> {
            secondsLeft--;
            updateTimerLabel();
            if (secondsLeft <= 0) {
                countdownTimer.stop();
                if (!answered) autoTimeout();
            }
        });
        countdownTimer.start();
    }

    private void updateTimerLabel() {
        timerLabel.setText("⏱  " + secondsLeft + "s");
        if (secondsLeft <= 5) timerLabel.setForeground(UITheme.ACCENT_RED);
        else if (secondsLeft <= 10) timerLabel.setForeground(UITheme.ACCENT_YELLOW);
        else timerLabel.setForeground(Color.WHITE);
    }

    private void autoTimeout() {
        answered = true;
        // Disable all options and reveal correct
        for (int i = 0; i < 4; i++) optionButtons[i].setEnabled(false);
        optionButtons[quiz.getCurrentQuestion().getCorrectIndex()]
                .setBackground(UITheme.OPTION_CORRECT);
        nextButton.setVisible(true);
        nextButton.setEnabled(true);
        timerLabel.setText("⏱  0s");
        timerLabel.setForeground(UITheme.ACCENT_RED);
    }

    private void selectOption(int idx) {
        if (answered) return;
        answered = true;
        selectedOption = idx;
        countdownTimer.stop();

        boolean correct = quiz.answerCurrent(idx);

        // Color all buttons
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setEnabled(false);
            if (i == quiz.getCurrentQuestion().getCorrectIndex()) {
                optionButtons[i].setBackground(UITheme.OPTION_CORRECT);
            } else if (i == idx && !correct) {
                optionButtons[i].setBackground(UITheme.OPTION_WRONG);
            }
        }

        // Show explanation tooltip briefly
        showExplanation(quiz.getCurrentQuestion().getExplanation(), correct);

        scoreLabel.setText("Score: " + quiz.getScore());
        nextButton.setVisible(true);
        nextButton.setEnabled(true);
    }

    private void showExplanation(String explanation, boolean correct) {
        String emoji = correct ? "✅" : "❌";
        JLabel tip = new JLabel("<html><body style='width:500px'>" + emoji + "  " + explanation + "</body></html>");
        tip.setFont(UITheme.FONT_SMALL);
        tip.setForeground(correct ? UITheme.ACCENT_GREEN : UITheme.ACCENT_RED);
        tip.setBorder(new EmptyBorder(4, 0, 0, 0));

        // Add to center temporarily
        JPanel center = (JPanel) ((BorderLayout) getContentPane().getLayout())
                .getLayoutComponent(BorderLayout.CENTER);
        // We'll show it as a dialog with auto-close
        // Simple: display in a lightweight popup near bottom
        Timer t = new Timer(3500, e -> center.repaint());
        t.setRepeats(false);
        t.start();
    }

    private void moveNext() {
        if (countdownTimer != null) countdownTimer.stop();
        boolean hasNext = quiz.next();
        if (!hasNext) {
            finishQuiz();
        } else {
            loadQuestion();
        }
    }

    private void finishQuiz() {
        quiz.finish();
        dispose();
        new ResultScreen(quiz);
    }
}
