
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class QuizApplication extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private List<Question> allQuestions;
    private List<Question> currentTopicQuestions;
    private int currentQuestionIndex;
    private int score;
    private String currentTopic;

    private JLabel questionLabel;
    private JRadioButton optionA, optionB, optionC, optionD;
    private ButtonGroup optionsGroup;
    private JButton nextButton;

    public QuizApplication() {
        setTitle("Java Quiz Application - Alper Kesmer");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        allQuestions = loadQuestions("questions.txt");

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createMenuPanel(), "Menu");
        mainPanel.add(createQuizPanel(), "Quiz");

        add(mainPanel);
        cardLayout.show(mainPanel, "Menu");
    }

    private List<Question> loadQuestions(String filename) {
        List<Question> questions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 7) {
                    questions.add(new Question(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6]));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading questions file: " + e.getMessage());
        }
        return questions;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JLabel titleLabel = new JLabel("Welcome to the Java Quiz Application", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel);

        String[] topics = {"Arrays", "Loops", "Conditional Statements", "Functions / Methods"};
        for (String topic : topics) {
            JButton btn = new JButton(topic);
            btn.addActionListener(e -> startQuiz(topic));
            panel.add(btn);
        }

        JButton exitBtn = new JButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));
        panel.add(exitBtn);

        return panel;
    }

    private JPanel createQuizPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        questionLabel = new JLabel("");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(questionLabel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1));
        optionA = new JRadioButton();
        optionB = new JRadioButton();
        optionC = new JRadioButton();
        optionD = new JRadioButton();

        optionsGroup = new ButtonGroup();
        optionsGroup.add(optionA);
        optionsGroup.add(optionB);
        optionsGroup.add(optionC);
        optionsGroup.add(optionD);

        optionsPanel.add(optionA);
        optionsPanel.add(optionB);
        optionsPanel.add(optionC);
        optionsPanel.add(optionD);
        panel.add(optionsPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next / Submit");
        nextButton.addActionListener(e -> processAnswer());
        panel.add(nextButton, BorderLayout.SOUTH);

        return panel;
    }

    private void startQuiz(String topic) {
        currentTopic = topic;
        currentTopicQuestions = new ArrayList<>();
        for (Question q : allQuestions) {
            if (q.getTopic().equals(topic)) {
                currentTopicQuestions.add(q);
            }
        }
        currentQuestionIndex = 0;
        score = 0;
        displayQuestion();
        cardLayout.show(mainPanel, "Quiz");
    }

    private void displayQuestion() {
        if (currentQuestionIndex < currentTopicQuestions.size()) {
            optionsGroup.clearSelection();
            Question q = currentTopicQuestions.get(currentQuestionIndex);
            questionLabel.setText("Question " + (currentQuestionIndex + 1) + ": " + q.getQuestionText());
            optionA.setText("A. " + q.getOptA());
            optionA.setActionCommand("A");
            optionB.setText("B. " + q.getOptB());
            optionB.setActionCommand("B");
            optionC.setText("C. " + q.getOptC());
            optionC.setActionCommand("C");
            optionD.setText("D. " + q.getOptD());
            optionD.setActionCommand("D");
        } else {
            finishQuiz();
        }
    }

    private void processAnswer() {
        if (optionsGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Please select an answer.");
            return;
        }
        String selectedAnswer = optionsGroup.getSelection().getActionCommand();
        Question q = currentTopicQuestions.get(currentQuestionIndex);

        if (selectedAnswer.equals(q.getCorrectAnswer())) {
            score++;
        }
        currentQuestionIndex++;
        displayQuestion();
    }

    private void finishQuiz() {
        int total = currentTopicQuestions.size();
        int wrong = total - score;

        String resultText = "Quiz Completed!\n"
                + "Topic: " + currentTopic + "\n"
                + "Total Questions: " + total + "\n"
                + "Correct Answers: " + score + "\n"
                + "Wrong Answers: " + wrong + "\n"
                + "Final Score: " + score + " / " + total;

        saveResult(resultText);

        JOptionPane.showMessageDialog(this, resultText, "Quiz Results", JOptionPane.INFORMATION_MESSAGE);
        cardLayout.show(mainPanel, "Menu");
    }

    private void saveResult(String resultText) {
        try (FileWriter fw = new FileWriter("results.txt", true); BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(resultText);
            bw.newLine();
            bw.write("-------------------------");
            bw.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving results: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new QuizApplication().setVisible(true);
        });
    }
}

class Question {

    private String topic;
    private String questionText;
    private String optA;
    private String optB;
    private String optC;
    private String optD;
    private String correctAnswer;

    public Question(String topic, String questionText, String optA, String optB, String optC, String optD, String correctAnswer) {
        this.topic = topic;
        this.questionText = questionText;
        this.optA = optA;
        this.optB = optB;
        this.optC = optC;
        this.optD = optD;
        this.correctAnswer = correctAnswer;
    }

    public String getTopic() {
        return topic;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getOptA() {
        return optA;
    }

    public String getOptB() {
        return optB;
    }

    public String getOptC() {
        return optC;
    }

    public String getOptD() {
        return optD;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }
}
