import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.net.URL;

/**
 * Task4Window provides the UI and logic for the "Circle Area and Circumference
 * Calculation" challenge in Shapeville.
 * <p>
 * Users select between area and circumference calculation, receive random
 * radius or diameter values,
 * and must calculate the correct result. The game tracks attempts, score, and
 * time, and provides feedback.
 * </p>
 *
 * Features:
 * <ul>
 * <li>Randomized radius or diameter for each calculation</li>
 * <li>Area and circumference calculation modes</li>
 * <li>Circle image display with formula and substituted values</li>
 * <li>Timer and scoring system</li>
 * <li>Integration with the KS2 game window and homepage</li>
 * </ul>
 *
 * Usage:
 * 
 * <pre>
 * KS2GameWindow ks2Window = new KS2GameWindow(mainPage);
 * new Task4Window(ks2Window).setVisible(true);
 * </pre>
 */
public class Task4Window extends JFrame {
    private KS2GameWindow ks2Window;
    private JComboBox<String> calculationSelector;
    private JLabel valueLabel;
    private JTextField answerField;
    private JButton submitButton;
    private JLabel timerLabel;
    private JLabel resultLabel;
    private JLabel circleImageLabel;
    private int attempts = 0;
    private int currentValue;
    private boolean isRadius;
    private double correctAnswer;
    private Timer timer;
    private int secondsLeft = 180; // 3 minutes
    private int score = 0;
    private JLabel scoreLabel;
    private boolean practicedAreaRadius = false;
    private boolean practicedAreaDiameter = false;
    private boolean practicedCircumferenceRadius = false;
    private boolean practicedCircumferenceDiameter = false;

    // Color constants - color-blind friendly palette
    private static final Color BACKGROUND_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = Color.BLACK;
    private static final Color TIMER_NORMAL_COLOR = Color.BLACK;
    private static final Color TIMER_WARNING_COLOR = Color.RED;
    private static final Color SUCCESS_COLOR = new Color(0, 153, 0); // Dark green, suitable for all color blindness
                                                                     // types
    private static final Color ERROR_COLOR = new Color(204, 0, 0); // Dark red, suitable for all color blindness types
    private static final Color BUTTON_COLOR = new Color(230, 230, 230);
    private static final Color SELECTED_BUTTON_COLOR = new Color(200, 200, 255);
    private static final double PI = 3.14;

    /**
     * Constructs a Task4Window for the circle area and circumference calculation
     * challenge.
     *
     * @param ks2Window the parent KS2 game window
     */
    public Task4Window(KS2GameWindow ks2Window) {
        this.ks2Window = ks2Window;
        setTitle("KS2 - Task 4: Area and Circumference Calculation of Circle");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        // Create top panel
        JPanel topPanel = new JPanel();
        topPanel.setBackground(BACKGROUND_COLOR);
        topPanel.setPreferredSize(new Dimension(900, 60));

        // Create title label
        JLabel titleLabel = new JLabel("Circle Area and Circumference Calculation Challenge!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        topPanel.add(titleLabel);

        // Create score label
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(TEXT_COLOR);
        topPanel.add(scoreLabel);

        // Create calculation type selector
        String[] calculations = { "Area", "Circumference" };
        calculationSelector = new JComboBox<>(calculations);
        calculationSelector.setFont(new Font("Arial", Font.PLAIN, 16));
        calculationSelector.addActionListener(e -> startNewCalculation());

        // Create label for displaying random value
        valueLabel = new JLabel();
        valueLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        // Create answer input field and submit button
        answerField = new JTextField(10);
        answerField.setFont(new Font("Arial", Font.PLAIN, 16));

        submitButton = new JButton("Submit Answer");
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setBackground(BUTTON_COLOR);
        submitButton.addActionListener(e -> checkAnswer());

        // Create timer label
        timerLabel = new JLabel("Time left: 3:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(TIMER_NORMAL_COLOR);

        // Create result label
        resultLabel = new JLabel();
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));

        // Create circle image label
        circleImageLabel = new JLabel();

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setPreferredSize(new Dimension(900, 60));
        JButton homeButton = createHomeButton();
        buttonPanel.add(homeButton);

        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add components to main panel
        addComponentWithSpacing(mainPanel, new JLabel("Select calculation type:"));
        addComponentWithSpacing(mainPanel, calculationSelector);
        addComponentWithSpacing(mainPanel, valueLabel);
        addComponentWithSpacing(mainPanel, new JLabel("Enter the result:"));
        addComponentWithSpacing(mainPanel, answerField);
        addComponentWithSpacing(mainPanel, submitButton);
        addComponentWithSpacing(mainPanel, timerLabel);
        addComponentWithSpacing(mainPanel, resultLabel);
        addComponentWithSpacing(mainPanel, circleImageLabel);

        // Add panels to window
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(mainPanel), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Adds a component to the panel with vertical spacing.
     *
     * @param panel     the panel to add to
     * @param component the component to add
     */
    private void addComponentWithSpacing(JPanel panel, Component component) {
        panel.add(component);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
    }

    /**
     * Starts a new calculation challenge, resets attempts, timer, and UI
     * components.
     */
    private void startNewCalculation() {
        if (timer != null) {
            timer.cancel();
        }
        attempts = 0;
        resultLabel.setText("");
        resultLabel.setForeground(TEXT_COLOR);
        generateRandomValue();
        calculateCorrectAnswer();
        displayCircleImage();
        startTimer();

        // Reset button and text field state
        submitButton.setEnabled(true);
        submitButton.setBackground(BUTTON_COLOR);
        answerField.setText("");
    }

    /**
     * Generates a random value for radius or diameter and updates the label.
     */
    private void generateRandomValue() {
        Random random = new Random();
        currentValue = random.nextInt(20) + 1;
        isRadius = random.nextBoolean();
        if (isRadius) {
            valueLabel.setText("Radius: " + currentValue + " cm");
        } else {
            valueLabel.setText("Diameter: " + currentValue + " cm");
        }
    }

    /**
     * Calculates the correct answer based on the selected calculation type and
     * value.
     */
    private void calculateCorrectAnswer() {
        String calculationType = (String) calculationSelector.getSelectedItem();
        if (calculationType.equals("Area")) {
            if (isRadius) {
                correctAnswer = PI * currentValue * currentValue;
            } else {
                correctAnswer = PI * (currentValue / 2.0) * (currentValue / 2.0);
            }
        } else {
            if (isRadius) {
                correctAnswer = 2 * PI * currentValue;
            } else {
                correctAnswer = PI * currentValue;
            }
        }
    }

    /**
     * Displays the circle image and shows the formula and substituted values.
     */
    private void displayCircleImage() {
        String imagePath = "resources/shapes/circle.png";
        try {
            URL resourceUrl = getClass().getResource(imagePath);
            if (resourceUrl == null) {
                circleImageLabel.setText("Circle image not found");
                return;
            }
            Image image = ImageIO.read(resourceUrl);

            // Calculate scaling ratio, keep aspect ratio
            int originalWidth = image.getWidth(null);
            int originalHeight = image.getHeight(null);
            int targetSize = Math.min(300, Math.min(originalWidth, originalHeight));
            double ratio = (double) targetSize / Math.max(originalWidth, originalHeight);

            int newWidth = (int) (originalWidth * ratio);
            int newHeight = (int) (originalHeight * ratio);

            Image scaled = image.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);

            ImageIcon icon = new ImageIcon(scaled);
            circleImageLabel.setIcon(icon);

            // Show formula and substituted values
            String calculationType = (String) calculationSelector.getSelectedItem();
            String formula;
            String substitutedValues;
            if (calculationType.equals("Area")) {
                if (isRadius) {
                    formula = "A = π * r^2";
                    substitutedValues = "A = " + PI + " * " + currentValue + "^2";
                    practicedAreaRadius = true;
                } else {
                    formula = "A = π * (d/2)^2";
                    substitutedValues = "A = " + PI + " * (" + currentValue + "/2)^2";
                    practicedAreaDiameter = true;
                }
            } else {
                if (isRadius) {
                    formula = "C = 2 * π * r";
                    substitutedValues = "C = 2 * " + PI + " * " + currentValue;
                    practicedCircumferenceRadius = true;
                } else {
                    formula = "C = π * d";
                    substitutedValues = "C = " + PI + " * " + currentValue;
                    practicedCircumferenceDiameter = true;
                }
            }
            resultLabel.setText("Formula: " + formula + ", Substituted values: " + substitutedValues);
        } catch (IOException e) {
            e.printStackTrace();
            circleImageLabel.setText("Error loading circle image");
        }
    }

    /**
     * Starts the countdown timer for the current challenge.
     */
    private void startTimer() {
        secondsLeft = 180;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (secondsLeft > 0) {
                    secondsLeft--;
                    int minutes = secondsLeft / 60;
                    int seconds = secondsLeft % 60;
                    timerLabel.setText("Time left: " + minutes + ":" + (seconds < 10 ? "0" : "") + seconds);

                    if (secondsLeft <= 30) {
                        timerLabel.setForeground(TIMER_WARNING_COLOR);
                    } else {
                        timerLabel.setForeground(TIMER_NORMAL_COLOR);
                    }
                } else {
                    timer.cancel();
                    // Handle time up logic
                    showResult(false);
                }
            }
        }, 0, 1000);
    }

    /**
     * Checks the user's answer, updates score and feedback, and handles attempts.
     */
    private void checkAnswer() {
        try {
            double userAnswer = Double.parseDouble(answerField.getText().trim());
            if (Math.abs(userAnswer - correctAnswer) < 0.01) {
                int points = calculatePoints();
                score += points;
                scoreLabel.setText("Score: " + score);
                resultLabel.setText("Correct! +" + points + " points");
                resultLabel.setForeground(SUCCESS_COLOR);

                // Update score on homepage
                ks2Window.mainPage.updateScore(score);
                // Assume 10% progress per completed task
                ks2Window.mainPage.updateProgress(ks2Window.mainPage.getProgress() + 10);
            } else {
                attempts++;
                if (attempts >= 3) {
                    resultLabel.setText("Wrong! Correct answer: " + correctAnswer);
                    resultLabel.setForeground(ERROR_COLOR);
                } else {
                    resultLabel.setText("Wrong! You have " + (3 - attempts) + " attempts left.");
                    resultLabel.setForeground(ERROR_COLOR);
                }
            }
        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter a valid number.");
            resultLabel.setForeground(ERROR_COLOR);
        }
    }

    /**
     * Calculates points based on the number of attempts.
     *
     * @return points earned for the current question
     */
    private int calculatePoints() {
        return switch (attempts) {
            case 0 -> 6;
            case 1 -> 4;
            case 2 -> 2;
            default -> 0;
        };
    }

    /**
     * Creates the Home button, which returns to the KS2 window.
     *
     * @return the Home button
     */
    private JButton createHomeButton() {
        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 16));
        homeButton.setBackground(BUTTON_COLOR);
        homeButton.addActionListener(e -> {
            ks2Window.setVisible(true);
            dispose();
        });
        return homeButton;
    }

    /**
     * Shows the result dialog and returns to the KS2 window.
     *
     * @param isCorrect true if the answer was correct, false if time ran out
     */
    private void showResult(boolean isCorrect) {
        String message;
        if (isCorrect) {
            message = "Correct! Your final score is: " + score;
        } else {
            message = "Time's up! Your final score is: " + score;
        }
        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        ks2Window.setVisible(true);
        dispose();
    }
}