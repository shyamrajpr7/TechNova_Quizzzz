package data;

import model.Question;
import java.util.*;

/**
 * QuestionBank — Central repository of all quiz questions.
 * Modular: each topic is a separate method. Easy to extend.
 */
public class QuestionBank {

    // ── Available Topics ─────────────────────────────────────
    public static final String TOPIC_JAVA     = "Java Programming";
    public static final String TOPIC_DSA      = "Data Structures";
    public static final String TOPIC_GENERAL  = "General Knowledge";
    public static final String TOPIC_CS       = "Computer Science";

    public static String[] getTopics() {
        return new String[]{ TOPIC_JAVA, TOPIC_DSA, TOPIC_CS, TOPIC_GENERAL };
    }

    /**
     * Returns a shuffled list of questions for the given topic.
     * @param topic  One of the TOPIC_* constants
     * @param count  How many questions to return
     */
    public static List<Question> getQuestions(String topic, int count) {
        List<Question> pool = switch (topic) {
            case TOPIC_JAVA    -> javaQuestions();
            case TOPIC_DSA     -> dsaQuestions();
            case TOPIC_CS      -> csQuestions();
            case TOPIC_GENERAL -> generalQuestions();
            default            -> generalQuestions();
        };
        Collections.shuffle(pool);
        return pool.subList(0, Math.min(count, pool.size()));
    }

    // ── Java Programming ────────────────────────────────────
    private static List<Question> javaQuestions() {
        List<Question> q = new ArrayList<>();

        q.add(new Question(
            "Which keyword is used to prevent a class from being subclassed in Java?",
            new String[]{"static", "abstract", "final", "sealed"},
            2, "'final' prevents inheritance. A final class cannot be extended.", TOPIC_JAVA
        ));
        q.add(new Question(
            "What is the default value of an int variable in Java?",
            new String[]{"null", "0", "-1", "undefined"},
            1, "Instance int fields default to 0. Local variables must be initialized explicitly.", TOPIC_JAVA
        ));
        q.add(new Question(
            "Which collection allows duplicate elements AND maintains insertion order?",
            new String[]{"HashSet", "TreeSet", "LinkedHashSet", "ArrayList"},
            3, "ArrayList is a List — it allows duplicates and preserves insertion order.", TOPIC_JAVA
        ));
        q.add(new Question(
            "What does the 'static' keyword mean for a method?",
            new String[]{"It runs only once", "It belongs to the class, not an instance",
                         "It cannot be overridden", "It is thread-safe"},
            1, "Static methods belong to the class and can be called without creating an object.", TOPIC_JAVA
        ));
        q.add(new Question(
            "Which interface must be implemented to make a class iterable with a for-each loop?",
            new String[]{"Comparable", "Serializable", "Iterable", "Runnable"},
            2, "Implementing Iterable<T> and its iterator() method enables the enhanced for-each loop.", TOPIC_JAVA
        ));
        q.add(new Question(
            "What is autoboxing in Java?",
            new String[]{"Converting int[] to Integer[]", "Automatic conversion between primitive and wrapper types",
                         "Boxing objects inside arrays", "Casting between number types"},
            1, "Autoboxing is the automatic conversion between primitives (int) and wrapper classes (Integer).", TOPIC_JAVA
        ));
        q.add(new Question(
            "Which exception is thrown when dividing an integer by zero?",
            new String[]{"NullPointerException", "IllegalArgumentException",
                         "ArithmeticException", "NumberFormatException"},
            2, "Integer division by zero throws ArithmeticException: / by zero.", TOPIC_JAVA
        ));
        q.add(new Question(
            "What is the output of: System.out.println(10 + 20 + \"Java\");",
            new String[]{"1020Java", "Java1020", "30Java", "Error"},
            2, "Operators evaluate left to right: 10+20=30, then 30+\"Java\"=\"30Java\".", TOPIC_JAVA
        ));
        q.add(new Question(
            "Which Java 8 feature allows functional-style operations on streams?",
            new String[]{"Generics", "Lambdas and Stream API", "Annotations", "Reflection"},
            1, "Java 8 introduced lambda expressions and the Stream API for functional operations.", TOPIC_JAVA
        ));
        q.add(new Question(
            "What is the purpose of the 'volatile' keyword?",
            new String[]{"Marks a variable as constant", "Ensures variable is read from main memory, not cache",
                         "Makes a variable static", "Prevents null assignment"},
            1, "'volatile' ensures visibility across threads — every read comes from main memory.", TOPIC_JAVA
        ));

        return q;
    }

    // ── Data Structures & Algorithms ────────────────────────
    private static List<Question> dsaQuestions() {
        List<Question> q = new ArrayList<>();

        q.add(new Question(
            "What is the time complexity of binary search on a sorted array?",
            new String[]{"O(n)", "O(log n)", "O(n log n)", "O(1)"},
            1, "Binary search halves the search space each step, giving O(log n) time.", TOPIC_DSA
        ));
        q.add(new Question(
            "Which data structure uses LIFO (Last In, First Out) order?",
            new String[]{"Queue", "Stack", "Heap", "Deque"},
            1, "A Stack follows LIFO — the last element pushed is the first to be popped.", TOPIC_DSA
        ));
        q.add(new Question(
            "What is the worst-case time complexity of QuickSort?",
            new String[]{"O(n log n)", "O(n)", "O(n²)", "O(log n)"},
            2, "QuickSort's worst case O(n²) occurs when the pivot is always the smallest or largest element.", TOPIC_DSA
        ));
        q.add(new Question(
            "Which traversal of a BST gives elements in sorted order?",
            new String[]{"Pre-order", "Post-order", "In-order", "Level-order"},
            2, "In-order traversal (left → root → right) of a BST visits nodes in ascending order.", TOPIC_DSA
        ));
        q.add(new Question(
            "What data structure is used internally by a HashMap?",
            new String[]{"Linked List", "Array of Linked Lists (Buckets)", "Binary Tree", "Stack"},
            1, "HashMap uses an array of buckets; each bucket is a linked list (or tree after Java 8).", TOPIC_DSA
        ));
        q.add(new Question(
            "What is the space complexity of Merge Sort?",
            new String[]{"O(1)", "O(log n)", "O(n)", "O(n²)"},
            2, "Merge Sort requires O(n) auxiliary space to hold the temporary merged arrays.", TOPIC_DSA
        ));
        q.add(new Question(
            "Which algorithm is used to find the shortest path in a weighted graph?",
            new String[]{"BFS", "DFS", "Dijkstra's", "Prim's"},
            2, "Dijkstra's algorithm finds the shortest path in a graph with non-negative weights.", TOPIC_DSA
        ));
        q.add(new Question(
            "A full binary tree has 7 nodes. How many leaf nodes does it have?",
            new String[]{"2", "3", "4", "5"},
            2, "A full binary tree with 7 nodes has 4 leaf nodes and 3 internal nodes.", TOPIC_DSA
        ));
        q.add(new Question(
            "What is a Min-Heap?",
            new String[]{"A tree where parent > children", "A tree where parent ≤ children",
                         "A sorted binary tree", "A complete graph"},
            1, "In a Min-Heap, every parent node is ≤ its children, so the root holds the minimum.", TOPIC_DSA
        ));
        q.add(new Question(
            "What does BFS use internally to traverse a graph?",
            new String[]{"Stack", "Queue", "Priority Queue", "Array"},
            1, "BFS uses a Queue (FIFO) to explore nodes level by level.", TOPIC_DSA
        ));

        return q;
    }

    // ── Computer Science Fundamentals ───────────────────────
    private static List<Question> csQuestions() {
        List<Question> q = new ArrayList<>();

        q.add(new Question(
            "What does CPU stand for?",
            new String[]{"Central Processing Unit", "Computer Processing Utility",
                         "Core Programming Unit", "Central Program Utility"},
            0, "CPU stands for Central Processing Unit — the main processor of a computer.", TOPIC_CS
        ));
        q.add(new Question(
            "Which layer of the OSI model handles routing?",
            new String[]{"Data Link", "Transport", "Network", "Session"},
            2, "The Network Layer (Layer 3) handles logical addressing and routing between networks.", TOPIC_CS
        ));
        q.add(new Question(
            "What is a deadlock in operating systems?",
            new String[]{"CPU overheating", "Two processes waiting for each other's resources indefinitely",
                         "Memory leak", "Stack overflow"},
            1, "Deadlock occurs when processes are stuck waiting for resources held by each other.", TOPIC_CS
        ));
        q.add(new Question(
            "Which sorting algorithm is stable by default?",
            new String[]{"Quick Sort", "Heap Sort", "Merge Sort", "Selection Sort"},
            2, "Merge Sort is stable — equal elements maintain their relative original order.", TOPIC_CS
        ));
        q.add(new Question(
            "What does SQL stand for?",
            new String[]{"Structured Query Language", "Simple Query Language",
                         "System Query Logic", "Sequential Query Layer"},
            0, "SQL stands for Structured Query Language, used to manage relational databases.", TOPIC_CS
        ));
        q.add(new Question(
            "Which HTTP method is idempotent and used to retrieve data?",
            new String[]{"POST", "PUT", "GET", "PATCH"},
            2, "GET is idempotent and safe — it retrieves data without modifying server state.", TOPIC_CS
        ));
        q.add(new Question(
            "What is virtual memory?",
            new String[]{"RAM extension using GPU", "Disk space used as extra RAM",
                         "CPU cache", "ROM memory"},
            1, "Virtual memory uses disk space to extend available RAM, managed by the OS.", TOPIC_CS
        ));
        q.add(new Question(
            "Which protocol is used to assign IP addresses automatically?",
            new String[]{"DNS", "HTTP", "DHCP", "FTP"},
            2, "DHCP (Dynamic Host Configuration Protocol) automatically assigns IP addresses.", TOPIC_CS
        ));
        q.add(new Question(
            "What is the function of a compiler?",
            new String[]{"Runs code line by line", "Translates high-level code to machine code",
                         "Debugs programs", "Manages memory"},
            1, "A compiler translates entire source code into machine code before execution.", TOPIC_CS
        ));
        q.add(new Question(
            "In OOP, what is polymorphism?",
            new String[]{"Hiding data", "One interface, multiple implementations",
                         "Inheriting properties", "Encapsulating methods"},
            1, "Polymorphism means one interface can have multiple implementations (method overriding/overloading).", TOPIC_CS
        ));

        return q;
    }

    // ── General Knowledge ───────────────────────────────────
    private static List<Question> generalQuestions() {
        List<Question> q = new ArrayList<>();

        q.add(new Question(
            "Which planet is known as the Red Planet?",
            new String[]{"Venus", "Jupiter", "Mars", "Saturn"},
            2, "Mars appears red due to iron oxide (rust) on its surface.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "Who wrote the theory of relativity?",
            new String[]{"Isaac Newton", "Nikola Tesla", "Albert Einstein", "Stephen Hawking"},
            2, "Albert Einstein published the Special Theory of Relativity in 1905.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "What is the capital of Japan?",
            new String[]{"Osaka", "Tokyo", "Kyoto", "Hiroshima"},
            1, "Tokyo is the capital and largest city of Japan.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "What is the speed of light approximately?",
            new String[]{"3 × 10⁶ m/s", "3 × 10⁸ m/s", "3 × 10¹⁰ m/s", "3 × 10⁴ m/s"},
            1, "The speed of light in vacuum is approximately 3 × 10⁸ metres per second.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "Which is the largest ocean on Earth?",
            new String[]{"Atlantic", "Indian", "Arctic", "Pacific"},
            3, "The Pacific Ocean covers more than 30% of Earth's surface, making it the largest.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "How many bones are in an adult human body?",
            new String[]{"196", "206", "216", "226"},
            1, "An adult human body has 206 bones. Babies are born with about 270-300 bones that fuse over time.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "What is the chemical symbol for Gold?",
            new String[]{"Go", "Gd", "Au", "Ag"},
            2, "Gold's symbol 'Au' comes from its Latin name 'Aurum'.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "Who painted the Mona Lisa?",
            new String[]{"Michelangelo", "Raphael", "Leonardo da Vinci", "Donatello"},
            2, "Leonardo da Vinci painted the Mona Lisa between 1503 and 1519.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "What is the smallest prime number?",
            new String[]{"0", "1", "2", "3"},
            2, "2 is the smallest and only even prime number.", TOPIC_GENERAL
        ));
        q.add(new Question(
            "Which country invented the World Wide Web?",
            new String[]{"USA", "UK", "Germany", "Japan"},
            1, "Tim Berners-Lee invented the World Wide Web in 1989 while working at CERN in Switzerland/UK.", TOPIC_GENERAL
        ));

        return q;
    }
}
