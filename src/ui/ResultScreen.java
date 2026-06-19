package ui;

import model.Question;
import model.Quiz;
import util.UITheme;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * ResultScreen — Shows final score, grade, time taken, and question review.
 */
public class ResultScreen extends JFrame {

    private final Quiz quiz;

    public ResultScreen(Quiz quiz) {
        this.quiz = quiz;
        setTitle("QuizMaster Pro — Results");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(UITheme.WINDOW_WIDTH, UITheme.WINDOW_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);

        buildUI();
        setVisible(true);
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, UITheme.BG_DARK,
                        0, getHeight(), new Color(10, 15, 35));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Decorative
                g2.setColor(new Color(80, 220, 160, 15));
                g2.fillOval(getWidth() - 200, -80, 300, 300);
            }
        };
        root.setOpaque(false);
        root.add(buildHeader(),      BorderLayout.NORTH);
        root.add(buildScrollArea(),  BorderLayout.CENTER);
        root.add(buildActionRow(),   BorderLayout.SOUTH);
        setContentPane(root);
    }

    // ── Header with Score Card ────────────────────────────────
    private JPanel buildHeader() {
        JPanel header = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = UITheme.getHeaderGradient(getWidth());
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setPreferredSize(new Dimension(UITheme.WINDOW_WIDTH, 170));
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(20, 0, 16, 0));

        // Performance label
        JLabel perf = new JLabel(quiz.getPerformanceLabel(), SwingConstants.CENTER);
        perf.setFont(UITheme.FONT_HEADING);
        perf.setForeground(Color.WHITE);
        perf.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Score
        JLabel scoreLabel = new JLabel(quiz.getScore() + " / " + quiz.getTotalQuestions(), SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 52));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Stats row
        JPanel statsRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        statsRow.setOpaque(false);
        statsRow.add(statChip("Grade", quiz.getGrade()));
        statsRow.add(statChip("Score", String.format("%.0f%%", quiz.getPercentage())));
        statsRow.add(statChip("Time", quiz.getTimeTakenSeconds() + "s"));
        statsRow.add(statChip("Player", quiz.getPlayerName()));
        statsRow.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(perf);
        header.add(Box.createVerticalStrut(4));
        header.add(scoreLabel);
        header.add(Box.createVerticalStrut(10));
        header.add(statsRow);

        return header;
    }

    private JLabel statChip(String label, String value) {
        JLabel chip = new JLabel("<html><center><span style='font-size:9px;color:#bbc'>"
                + label + "</span><br><b>" + value + "</b></center></html>",
                SwingConstants.CENTER) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        chip.setFont(UITheme.FONT_BODY);
        chip.setForeground(Color.WHITE);
        chip.setPreferredSize(new Dimension(100, 50));
        chip.setOpaque(false);
        return chip;
    }

    // ── Scrollable Review Area ───────────────────────────────
    private JScrollPane buildScrollArea() {
        JPanel reviewPanel = new JPanel();
        reviewPanel.setLayout(new BoxLayout(reviewPanel, BoxLayout.Y_AXIS));
        reviewPanel.setOpaque(false);
        reviewPanel.setBorder(new EmptyBorder(16, 36, 16, 36));

        JLabel reviewTitle = new JLabel("  Question Review");
        reviewTitle.setFont(UITheme.FONT_HEADING);
        reviewTitle.setForeground(UITheme.TEXT_SECONDARY);
        reviewTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        reviewPanel.add(reviewTitle);
        reviewPanel.add(Box.createVerticalStrut(10));

        List<Question> questions = quiz.getQuestions();
        int[] userAnswers = quiz.getUserAnswers();
        String[] prefixes = {"A", "B", "C", "D"};

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            int userAns = userAnswers[i];
            boolean correct = q.isCorrect(userAns);

            HomeScreen.RoundedPanel card = new HomeScreen.RoundedPanel(10,
                    correct ? new Color(20, 55, 40) : new Color(60, 18, 22));
            card.setLayout(new BorderLayout(10, 6));
            card.setBorder(new EmptyBorder(14, 18, 14, 18));
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            // Question text
            JLabel qText = new JLabel("<html><body style='width:580px'>"
                    + (i + 1) + ". " + q.getQuestionText() + "</body></html>");
            qText.setFont(UITheme.FONT_BODY);
            qText.setForeground(UITheme.TEXT_PRIMARY);
            card.add(qText, BorderLayout.NORTH);

            // Answer row
            JPanel ansRow = new JPanel(new GridLayout(1, 2, 10, 0));
            ansRow.setOpaque(false);

            String userAnsText = (userAns == -1) ? "⏱ Time Out" :
                    prefixes[userAns] + ". " + q.getOptions()[userAns];
            String correctText = prefixes[q.getCorrectIndex()] + ". " + q.getCorrectAnswer();

            JLabel yourAns = new JLabel((correct ? "✅ " : "❌ ") + "Your: " + userAnsText);
            yourAns.setFont(UITheme.FONT_SMALL);
            yourAns.setForeground(correct ? UITheme.ACCENT_GREEN : UITheme.ACCENT_RED);

            JLabel corrAns = new JLabel("✅ Correct: " + correctText);
            corrAns.setFont(UITheme.FONT_SMALL);
            corrAns.setForeground(UITheme.ACCENT_GREEN);

            ansRow.add(yourAns);
            if (!correct) ansRow.add(corrAns);
            else ansRow.add(new JLabel(""));

            card.add(ansRow, BorderLayout.CENTER);

            // Explanation
            JLabel exp = new JLabel("<html><i>" + q.getExplanation() + "</i></html>");
            exp.setFont(UITheme.FONT_SMALL);
            exp.setForeground(UITheme.TEXT_SECONDARY);
            card.add(exp, BorderLayout.SOUTH);

            reviewPanel.add(card);
            reviewPanel.add(Box.createVerticalStrut(8));
        }

        JScrollPane scroll = new JScrollPane(reviewPanel);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getVerticalScrollBar().setBackground(UITheme.BG_DARK);
        return scroll;
    }

    // ── Action Buttons ────────────────────────────────────────
    private JPanel buildActionRow() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 14));
        bar.setOpaque(false);

        JButton playAgain = makeButton("Play Again", UITheme.ACCENT_BLUE, UITheme.ACCENT_PURPLE);
        playAgain.addActionListener(e -> { dispose(); new HomeScreen(); });

        JButton exit = makeButton("Exit", new Color(60, 70, 110), new Color(80, 95, 140));
        exit.addActionListener(e -> System.exit(0));

        bar.add(playAgain);
        bar.add(exit);
        return bar;
    }

    private JButton makeButton(String text, Color from, Color to) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, from, getWidth(), 0, to));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(UITheme.FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(150, 42));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
