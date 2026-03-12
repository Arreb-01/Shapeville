import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Extra1GameWindow provides the UI and logic for the "Compound Shape Area
 * Calculation" bonus game in Shapeville.
 * <p>
 * Users are presented with compound shape images and must calculate the area.
 * The game tracks attempts, score, and time, and provides feedback for each
 * answer.
 * </p>
 *
 * Features:
 * <ul>
 * <li>Compound shape area calculation with images</li>
 * <li>Timer and scoring system</li>
 * <li>Solution image display after incorrect attempts</li>
 * <li>Integration with the homepage</li>
 * </ul>
 *
 * Usage:
 * 
 * <pre>
 * ShapevilleHomepage homepage = new ShapevilleHomepage();
 * new Extra1GameWindow(homepage).setVisible(true);
 * </pre>
 */
public class Extra1GameWindow extends JFrame {
    private final ShapevilleHomepage mainPage;
    private final JTextField answerField;
    private final JLabel feedbackLabel;
    private final JButton submitBtn;
    private final JButton homeBtn;
    private final JPanel drawingPanel;
    private final JLabel scoreLabel;
    private final JLabel timerLabel;

    private int shapeIndex = 0;
    private double correctAnswer = 0;
    private int attempt = 0;
    private int score = 0;
    private Timer timer;
    private int timeLeft = 300;
    private boolean showSolution = false;

    // Maximum image width limit to ensure images are fully displayed
    private static final int MAX_IMAGE_WIDTH = 600;
    // Scoring rules
    private static final int FIRST_ATTEMPT_SCORE = 6;
    private static final int SECOND_ATTEMPT_SCORE = 4;
    private static final int THIRD_ATTEMPT_SCORE = 2;

    // Color constants
    private static final Color BG_WHITE = Color.WHITE;
    private static final Color TEXT_BLACK = Color.BLACK;
    private static final Color TIMER_WARNING = Color.RED;
    private static final Color SUCCESS_GREEN = new Color(0, 153, 0);
    private static final Color ERROR_RED = new Color(204, 0, 0);
    private static final Color BUTTON_GRAY = new Color(230, 230, 230);

    // Question configuration
    private final double[] correctAreas = { 321.0, 598.0, 288.0, 18.0, 3456.0, 174.0 };
    private final String[] QUESTION_IMGS = { "q_1", "q_2", "q_3", "q_4", "q_5", "q_6" };
    private final String[] SOLUTION_IMGS = { "a_1", "a_2", "a_3", "a_4", "a_5", "a_6" };

    /**
     * Constructs an Extra1GameWindow for the compound shape area calculation bonus
     * game.
     *
     * @param mainPage the main Shapeville homepage
     */
    public Extra1GameWindow(ShapevilleHomepage mainPage) {
        this.mainPage = mainPage;
        setTitle("Bonus 1: Compound Shapes Area Calculation");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(BG_WHITE);

        // Top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPanel.setBackground(BG_WHITE);

        JLabel title = new JLabel("Compound Shape Area Calculation");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        topPanel.add(title);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(scoreLabel);

        timerLabel = new JLabel("Time: 5:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        topPanel.add(timerLabel);

        add(topPanel, BorderLayout.NORTH);

        // Drawing panel
        drawingPanel = new DrawingPanel();
        add(drawingPanel, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(BG_WHITE);

        // Input area
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(BG_WHITE);

        JLabel prompt = new JLabel("Enter Area:");
        prompt.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(prompt);

        answerField = new JTextField(10);
        answerField.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(answerField);

        submitBtn = new JButton("Submit");
        submitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        submitBtn.setBackground(BUTTON_GRAY);
        submitBtn.addActionListener(e -> checkAnswer());
        inputPanel.add(submitBtn);

        bottomPanel.add(inputPanel);

        // Feedback label
        feedbackLabel = new JLabel("", JLabel.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        feedbackLabel.setPreferredSize(new Dimension(800, 30));
        bottomPanel.add(feedbackLabel);

        // Home button
        homeBtn = new JButton("Home");
        homeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        homeBtn.setBackground(BUTTON_GRAY);
        homeBtn.addActionListener(e -> returnToHome());

        JPanel homeBtnPanel = new JPanel();
        homeBtnPanel.setBackground(BG_WHITE);
        homeBtnPanel.add(homeBtn);
        bottomPanel.add(homeBtnPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
        generateQuestion();
        startTimer();
    }

    /**
     * Generates a new question or ends the game if all questions are completed.
     */
    private void generateQuestion() {
        if (shapeIndex >= correctAreas.length) {
            showResult("🎉 All shapes completed!\nFinal Score: " + score);
            return;
        }

        correctAnswer = correctAreas[shapeIndex];
        answerField.setText("");
        attempt = 0;
        showSolution = false;
        feedbackLabel.setText("");
        drawingPanel.repaint();
    }

    /**
     * Checks the user's answer, updates score and feedback, and handles attempts.
     */
    private void checkAnswer() {
        try {
            double userAnswer = Double.parseDouble(answerField.getText().trim());

            if (Math.abs(userAnswer - correctAnswer) < 0.5) {
                int points = calculatePoints();
                score += points;
                scoreLabel.setText("Score: " + score);

                String attemptText = getAttemptText();
                feedbackLabel.setText("✅ Correct! " + attemptText + " +" + points + " Points");
                feedbackLabel.setForeground(SUCCESS_GREEN);
                submitBtn.setEnabled(false);

                Timer delay = new Timer();
                delay.schedule(new TimerTask() {
                    @Override
                    public void run() {
                        SwingUtilities.invokeLater(() -> {
                            shapeIndex++;
                            generateQuestion();
                            submitBtn.setEnabled(true);
                        });
                    }
                }, 1500);
            } else {
                attempt++;
                if (attempt >= 3) {
                    feedbackLabel.setText("❌ Correct Answer: " + correctAnswer);
                    feedbackLabel.setForeground(ERROR_RED);
                    showSolution = true;
                    drawingPanel.repaint();
                    submitBtn.setEnabled(false);

                    Timer delay = new Timer();
                    delay.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            SwingUtilities.invokeLater(() -> {
                                shapeIndex++;
                                generateQuestion();
                                submitBtn.setEnabled(true);
                            });
                        }
                    }, 3000);
                } else {
                    feedbackLabel.setText("❌ Wrong! Remaining Attempts: " + (3 - attempt));
                    feedbackLabel.setForeground(ERROR_RED);
                }
            }
        } catch (NumberFormatException ex) {
            feedbackLabel.setText("⚠ Please enter a valid number");
            feedbackLabel.setForeground(ERROR_RED);
        }
    }

    /**
     * Calculates points based on the number of attempts.
     *
     * @return points earned for the current question
     */
    private int calculatePoints() {
        return switch (attempt) {
            case 0 -> FIRST_ATTEMPT_SCORE;
            case 1 -> SECOND_ATTEMPT_SCORE;
            case 2 -> THIRD_ATTEMPT_SCORE;
            default -> 0;
        };
    }

    /**
     * Returns the attempt text based on the current attempt number.
     *
     * @return the attempt text
     */
    private String getAttemptText() {
        return switch (attempt) {
            case 0 -> "First try!";
            case 1 -> "Second try!";
            case 2 -> "Third try!";
            default -> "";
        };
    }

    /**
     * Returns to the homepage and cancels the timer.
     */
    private void returnToHome() {
        if (timer != null)
            timer.cancel();
        mainPage.setVisible(true);
        dispose();
    }

    /**
     * Starts the countdown timer for the current challenge.
     */
    private void startTimer() {
        timeLeft = 300;
        if (timer != null)
            timer.cancel();

        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (timeLeft > 0) {
                        timeLeft--;
                        int minutes = timeLeft / 60;
                        int seconds = timeLeft % 60;
                        timerLabel.setText("Time: " + minutes + ":" + (seconds < 10 ? "0" : "") + seconds);

                        if (timeLeft <= 30) {
                            timerLabel.setForeground(TIMER_WARNING);
                        } else {
                            timerLabel.setForeground(TEXT_BLACK);
                        }
                    } else {
                        timer.cancel();
                        showResult("⏱ Time's Up!\nFinal Score: " + score);
                    }
                });
            }
        }, 0, 1000);
    }

    /**
     * Shows the result dialog and returns to the homepage.
     *
     * @param message the message to display in the dialog
     */
    private void showResult(String message) {
        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        returnToHome();
    }

    /**
     * DrawingPanel is a custom JPanel for displaying question and solution images.
     */
    class DrawingPanel extends JPanel {
        private final ImageIcon[] questionIcons;
        private final ImageIcon[] solutionIcons;

        /**
         * Constructs a DrawingPanel and preloads question and solution images.
         */
        public DrawingPanel() {
            questionIcons = new ImageIcon[QUESTION_IMGS.length];
            solutionIcons = new ImageIcon[SOLUTION_IMGS.length];

            // Preload images
            for (int i = 0; i < QUESTION_IMGS.length; i++) {
                questionIcons[i] = loadImage("images/" + QUESTION_IMGS[i] + ".png");
                solutionIcons[i] = loadImage("images/" + SOLUTION_IMGS[i] + ".png");
            }
        }

        /**
         * Safely loads an image from the given path.
         *
         * @param path the image file path
         * @return the loaded ImageIcon
         */
        private ImageIcon loadImage(String path) {
            ImageIcon icon = new ImageIcon(path);
            if (icon.getImageLoadStatus() != MediaTracker.COMPLETE) {
                System.err.println("Failed to load image: " + path);
                return new ImageIcon();
            }
            return icon;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (shapeIndex >= QUESTION_IMGS.length)
                return;

            ImageIcon icon = showSolution ? solutionIcons[shapeIndex] : questionIcons[shapeIndex];

            if (icon.getImageLoadStatus() != MediaTracker.COMPLETE) {
                g.setColor(ERROR_RED);
                g.setFont(new Font("Arial", Font.BOLD, 16));
                g.drawString("Image Load Error", 20, 40);
                return;
            }

            // Scale image to fit window
            Image img = icon.getImage();
            int imgWidth = img.getWidth(this);
            int imgHeight = img.getHeight(this);

            // If image width exceeds max limit, scale proportionally
            if (imgWidth > MAX_IMAGE_WIDTH) {
                double scaleFactor = (double) MAX_IMAGE_WIDTH / imgWidth;
                imgWidth = MAX_IMAGE_WIDTH;
                imgHeight = (int) (imgHeight * scaleFactor);

                // Create scaled image
                BufferedImage resizedImg = new BufferedImage(imgWidth, imgHeight, BufferedImage.TYPE_INT_RGB);
                Graphics2D g2d = resizedImg.createGraphics();
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2d.drawImage(img, 0, 0, imgWidth, imgHeight, this);
                g2d.dispose();

                img = resizedImg;
            }

            // Center the image
            int x = (getWidth() - imgWidth) / 2;
            int y = (getHeight() - imgHeight) / 2;
            g.drawImage(img, x, y, this);

            // Draw question info
            g.setFont(new Font("Arial", Font.BOLD, 16));
            if (!showSolution) {
                g.setColor(TEXT_BLACK);
                g.drawString("Shape #" + (shapeIndex + 1), 20, 40);
                g.drawString("Area = ?", 20, 60);
            } else {
                g.setColor(SUCCESS_GREEN);
                g.drawString("Solution for Shape #" + (shapeIndex + 1), 20, 40);
            }
        }
    }
}