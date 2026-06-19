package model;

/**
 * Question — Represents a single quiz question with options and metadata.
 */
public class Question {

    private final String questionText;
    private final String[] options;       // Always 4 options
    private final int correctIndex;       // 0-based index of correct answer
    private final String explanation;     // Shown after answering
    private final String category;

    public Question(String questionText, String[] options,
                    int correctIndex, String explanation, String category) {
        if (options.length != 4) throw new IllegalArgumentException("Exactly 4 options required.");
        this.questionText = questionText;
        this.options      = options;
        this.correctIndex = correctIndex;
        this.explanation  = explanation;
        this.category     = category;
    }

    // ── Getters ─────────────────────────────────────────────
    public String   getQuestionText() { return questionText; }
    public String[] getOptions()      { return options; }
    public int      getCorrectIndex() { return correctIndex; }
    public String   getCorrectAnswer(){ return options[correctIndex]; }
    public String   getExplanation()  { return explanation; }
    public String   getCategory()     { return category; }

    public boolean isCorrect(int selectedIndex) {
        return selectedIndex == correctIndex;
    }
}
