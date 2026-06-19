package model;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Quiz — Manages the active quiz session state.
 * Tracks current question, answers, score, and timing.
 */
public class Quiz {

    private final List<Question> questions;
    private final int[]          userAnswers;   // -1 = unanswered
    private int                  currentIndex;
    private int                  score;
    private long                 startTime;
    private long                 endTime;
    private final String         playerName;
    private final String         topic;

    public Quiz(List<Question> questions, String playerName, String topic) {
        this.questions   = new ArrayList<>(questions);
        this.playerName  = playerName;
        this.topic       = topic;
        this.userAnswers = new int[questions.size()];
        java.util.Arrays.fill(userAnswers, -1);
        this.currentIndex = 0;
        this.score        = 0;
    }

    /** Start the quiz timer. */
    public void start() {
        this.startTime = System.currentTimeMillis();
    }

    /** Finish the quiz and record end time. */
    public void finish() {
        this.endTime = System.currentTimeMillis();
    }

    /** Answer the current question. Returns true if correct. */
    public boolean answerCurrent(int selectedIndex) {
        Question q = getCurrentQuestion();
        userAnswers[currentIndex] = selectedIndex;
        if (q.isCorrect(selectedIndex)) {
            score++;
            return true;
        }
        return false;
    }

    /** Move to next question. Returns false if already at end. */
    public boolean next() {
        if (currentIndex < questions.size() - 1) {
            currentIndex++;
            return true;
        }
        return false;
    }

    // ── Getters ─────────────────────────────────────────────
    public Question getCurrentQuestion()   { return questions.get(currentIndex); }
    public int      getCurrentIndex()      { return currentIndex; }
    public int      getTotalQuestions()    { return questions.size(); }
    public int      getScore()             { return score; }
    public int[]    getUserAnswers()       { return userAnswers; }
    public List<Question> getQuestions()   { return questions; }
    public String   getPlayerName()        { return playerName; }
    public String   getTopic()             { return topic; }
    public boolean  isLastQuestion()       { return currentIndex == questions.size() - 1; }

    public long getTimeTakenSeconds() {
        return (endTime - startTime) / 1000;
    }

    public double getPercentage() {
        return (score * 100.0) / questions.size();
    }

    public String getGrade() {
        double pct = getPercentage();
        if (pct >= 90) return "A+";
        if (pct >= 80) return "A";
        if (pct >= 70) return "B";
        if (pct >= 60) return "C";
        if (pct >= 50) return "D";
        return "F";
    }

    public String getPerformanceLabel() {
        double pct = getPercentage();
        if (pct >= 90) return "Excellent! 🏆";
        if (pct >= 70) return "Good Job! 👏";
        if (pct >= 50) return "Keep Practicing 📚";
        return "Needs Improvement 💪";
    }
}
