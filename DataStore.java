package lnlearningsystem;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import lnlearningsystem.model.Level;
import lnlearningsystem.model.Question;
import lnlearningsystem.model.QuizResult;
import lnlearningsystem.model.Role;
import lnlearningsystem.model.User;

public class DataStore {
    private static final String USERS_FILE = "users.ser";
    private static final String QUESTIONS_FILE = "questions.ser";
    private static final String RESULTS_FILE = "results.ser";

    public Map<String, User> users = new HashMap<>();
    public Map<UUID, Question> questions = new HashMap<>();
    public Map<UUID, QuizResult> results = new HashMap<>();

    private static DataStore instance;

    private DataStore() { load(); }

    public static synchronized DataStore get() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    @SuppressWarnings("unchecked")
    private void load() {
        // users
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USERS_FILE))) {
            users = (Map<String, User>) ois.readObject();
        } catch (Exception ignored) {}

        // questions
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(QUESTIONS_FILE))) {
            questions = (Map<UUID, Question>) ois.readObject();
        } catch (Exception ignored) {}

        // results
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(RESULTS_FILE))) {
            results = (Map<UUID, QuizResult>) ois.readObject();
        } catch (Exception ignored) {}

        // If no users exist, create a default teacher and a student
        if (users.isEmpty()) {
            User teacher = new User("admin", "admin", Role.TEACHER);
            User student = new User("student", "student", Role.STUDENT);
            users.put(teacher.username, teacher);
            users.put(student.username, student);
        }

        // If no questions exist, create sample questions
        if (questions.isEmpty()) populateSampleQuestions();
    }

    public synchronized void saveAll() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
        } catch (Exception e) { e.printStackTrace(); }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(QUESTIONS_FILE))) {
            oos.writeObject(questions);
        } catch (Exception e) { e.printStackTrace(); }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RESULTS_FILE))) {
            oos.writeObject(results);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void populateSampleQuestions() {
        addQuestion(new Question("Literacy", Level.BEGINNER, "Which word is a noun?",
                "Run", "Happy", "Dog", "Quickly", 2));
        addQuestion(new Question("Literacy", Level.INTERMEDIATE, "Choose the synonym of 'big':",
                "Tiny", "Large", "Slow", "Happy", 1));
        addQuestion(new Question("Numeracy", Level.BEGINNER, "What is 2 + 3?",
                "4", "5", "6", "7", 1));
        addQuestion(new Question("Numeracy", Level.INTERMEDIATE, "What is 12 * 3?",
                "36", "24", "26", "32", 0));
        addQuestion(new Question("Spelling", Level.BEGINNER, "Which is the correct spelling?",
                "Recieve", "Receive", "Receve", "Recive", 1));
        addQuestion(new Question("Vocabulary", Level.ADVANCED, "Choose the word closest to 'aberration':",
                "Normality", "Deviation", "Calm", "Increase", 1));
        addQuestion(new Question("Math", Level.ADVANCED, "What is the derivative of x^2?",
                "x", "2x", "x^2", "2", 1));
        addQuestion(new Question("Literacy", Level.ADVANCED, "Identify the passive voice sentence:",
                "The cat chased the mouse.", "The mouse was chased by the cat.", "They will clean the room.", "He eats an apple.", 1));
        saveAll();
    }

    public synchronized void addQuestion(Question q) {
        questions.put(q.id, q);
        saveAll();
    }

    public synchronized void updateQuestion(Question q) {
        questions.put(q.id, q);
        saveAll();
    }

    public synchronized void deleteQuestion(UUID id) {
        questions.remove(id);
        saveAll();
    }

    public synchronized void addUser(User u) {
        users.put(u.username, u);
        saveAll();
    }

    public synchronized void addResult(QuizResult r) {
        results.put(r.id, r);
        User u = users.get(r.username);
        if (u != null) {
            u.resultIds.add(r.id);
        }
        saveAll();
    }

    public List<String> getCategories() {
        return questions.values().stream()
                .map(q -> q.category)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Question> getQuestionsFiltered(String category, Level level) {
        return questions.values().stream()
                .filter(q -> (category == null || q.category.equals(category)) && (level == null || q.level == level))
                .collect(Collectors.toList());
    }
}