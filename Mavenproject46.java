package com.mycompany.mavenproject46;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


class GameFrame extends JFrame {

    private JTextField nameField;
    private JLabel messageLabel;
    private JButton startButton;
    private String playerName;
    private Puzzle puzzle;

    public GameFrame() {
        setTitle("A Programmer's Challenge");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.ORANGE);
        topPanel.setLayout(new FlowLayout());
        JLabel titleLabel = new JLabel("A Programmer's Challenge");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.BLACK);
        centerPanel.setLayout(new GridLayout(3, 1, 10, 10));

        JLabel nameLabel = new JLabel("Enter Your Name:");
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        centerPanel.add(nameLabel);

        nameField = new JTextField(5);  // Reduced size for the name field
        nameField.setFont(new Font("Arial", Font.PLAIN, 18));
        nameField.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(nameField);

        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setForeground(Color.RED);
        centerPanel.add(messageLabel);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLACK);
        startButton = new JButton("Start Game");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));
        startButton.setBackground(Color.ORANGE);
        startButton.setForeground(Color.BLACK);
        bottomPanel.add(startButton);
        add(bottomPanel, BorderLayout.SOUTH);

        startButton.addActionListener(new StartGameListener());

        setVisible(true);
    }

    private class StartGameListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            playerName = nameField.getText().trim();
            if (playerName.isEmpty()) {
                messageLabel.setText("Name cannot be empty!");
                return;
            }
            messageLabel.setText("");
            dispose(); // Close the name input window
            puzzle = new Puzzle(playerName);
        }
    }
}

class Puzzle {

    private JFrame frame;
    private JTextArea puzzleArea;
    private JTextField answerField;
    private JButton submitButton, hintButton;
    private JLabel scoreLabel;
    private JLabel hintLabel;

    private String[] puzzles = {
        "public class Main { \n public static void main(String[] args) { \n System.out.println(\"Hello World!\") \n } \n }",
        "public class ReverseString {\n public static void main(String[] args) {\n String str = hello;\n String reversed = new StringBuilder(str).reverse().toString();\n System.out.println(reversed);\n }\n }",
        "public class ArrayExample {\n public static void main(String[] args) {\n int[] arr = new int[5];\n arr[5] = 10;\n System.out.println(arr[5]);\n }\n }",
        "public class Casting {\n public static void main(String[] args) {\n int num = (int) 5.5;\n System.out.println(num);\n }\n }",
        "public class IfElse {\n public static void main(String[] args) {\n if (true) \n System.out.println(\"True statement\");\n else; \n System.out.println(\"False statement\");\n }\n }",
        "public class Loop {\n public static void main(String[] args) {\n for (int i = 0; i < 10; i++) {\n System.out.println(i)\n }\n }\n }"
    };

    private String[] correctCode = {
        ";", // Missing semicolon
        "\"hello\"", // Missing double quotes
        "array error", // Out-of-bounds index
        "double int", // Improper casting
        "{", // Incorrect semicolon
        ";" // Missing semicolon in loop
    };

    private String[] hints = {
        "Missing Terminator",
        "Missing String Quotation",
        "Check array indexing limits",
        "Check the casting type",
        "Check the else block syntax",
        "Check semicolon after loop statement"
    };

    private int currentPuzzle = 0;
    private int score = 0;

    public Puzzle(String playerName) {
        createGameFrame(playerName);
    }

    private void createGameFrame(String playerName) {
        frame = new JFrame("A Programmer's Challenge");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.ORANGE);
        JLabel nameLabel = new JLabel("Player: " + playerName + " | Score: " + score);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        nameLabel.setForeground(Color.BLACK);
        topPanel.add(nameLabel);
        frame.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());

        puzzleArea = new JTextArea(puzzles[currentPuzzle]);
        puzzleArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        puzzleArea.setEditable(false);
        centerPanel.add(new JScrollPane(puzzleArea), BorderLayout.CENTER);

        JPanel answerPanel = new JPanel();
        answerPanel.setLayout(new FlowLayout());
        JLabel answerLabel = new JLabel("Your Answer:");
        answerLabel.setForeground(Color.WHITE);
        answerField = new JTextField(12);  // Made it 2.5 times longer
        submitButton = new JButton("Submit");
        submitButton.setBackground(Color.ORANGE);
        submitButton.setForeground(Color.BLACK);

        answerPanel.setBackground(Color.BLACK);
        answerLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        answerField.setFont(new Font("Arial", Font.PLAIN, 18));
        answerPanel.add(answerLabel);
        answerPanel.add(answerField);
        answerPanel.add(submitButton);
        centerPanel.add(answerPanel, BorderLayout.SOUTH);

        frame.add(centerPanel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(Color.ORANGE);
        rightPanel.setLayout(new BorderLayout());
        hintButton = new JButton("Hint");
        hintButton.setFont(new Font("Arial", Font.BOLD, 16));
        hintButton.setBackground(Color.BLACK);
        hintButton.setForeground(Color.ORANGE);

        hintLabel = new JLabel("", SwingConstants.CENTER);
        hintLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        hintLabel.setForeground(Color.BLACK);

        rightPanel.add(hintButton, BorderLayout.NORTH);
        rightPanel.add(hintLabel, BorderLayout.CENTER);
        frame.add(rightPanel, BorderLayout.EAST);

        submitButton.addActionListener(new SubmitListener());
        hintButton.addActionListener(new HintListener());

        frame.setVisible(true);
    }

    private class SubmitListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String userAnswer = answerField.getText().trim();
            String correctAnswer = correctCode[currentPuzzle];

            if (userAnswer.equalsIgnoreCase(correctAnswer)) {
                score += 30;
                updateScoreLabel();  // Update score immediately

                currentPuzzle++;
                if (currentPuzzle < puzzles.length) {
                    puzzleArea.setText(puzzles[currentPuzzle]);
                    hintLabel.setText("");
                    answerField.setText("");
                } else {
                    frame.dispose();
                    showCongratulations();
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Incorrect answer. Try again!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class HintListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            hintLabel.setText("Hint: " + hints[currentPuzzle]);
        }
    }

    private void updateScoreLabel() {
        // Update score display in the top panel
        JLabel scoreLabel = (JLabel) ((JPanel) frame.getContentPane().getComponent(0)).getComponent(0);
        scoreLabel.setText("Player: | Score: " + score);
    }

    private void showCongratulations() {
        // Show the congratulations window
        JFrame congratsFrame = new JFrame("Congratulations!");
        congratsFrame.setSize(600, 400);
        congratsFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        congratsFrame.setLayout(new BorderLayout());

        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BorderLayout());
        JLabel messageLabel = new JLabel("Congratulations! You completed all puzzles!", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 18));
        messagePanel.add(messageLabel, BorderLayout.CENTER);

        JLabel scoreLabel = new JLabel("High Score: " + score, SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        messagePanel.add(scoreLabel, BorderLayout.SOUTH);

        congratsFrame.add(messagePanel, BorderLayout.CENTER);
        congratsFrame.setLocationRelativeTo(null); // Center the congrats window on screen

        congratsFrame.setVisible(true);
    }
    
}
public class Mavenproject46 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GameFrame();
        });
    }
}