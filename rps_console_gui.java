package com.michaelsemera.rockpaperscissors;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * Console-based version of the game
 */
public class ConsoleGame {
    private final GameEngine engine;
    private final Scanner scanner;
    
    // ANSI colour codes (UK spelling)
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_PURPLE = "\u001B[35m";
    private static final String ANSI_CYAN = "\u001B[36m";
    private static final String ANSI_BOLD = "\u001B[1m";
    
    public ConsoleGame() {
        this.engine = new GameEngine();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        displayWelcome();
        
        boolean playing = true;
        while (playing) {
            displayMainMenu();
            int choice = getMenuChoice(1, 5);
            
            switch (choice) {
                case 1 -> playQuickMatch();
                case 2 -> playBestOfSeries();
                case 3 -> changeDifficulty();
                case 4 -> displayStatistics();
                case 5 -> playing = false;
            }
        }
        
        displayGoodbye();
        scanner.close();
    }
    
    private void displayWelcome() {
        clearScreen();
        System.out.println(ANSI_CYAN + ANSI_BOLD);
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║                                                       ║");
        System.out.println("║          ROCK - PAPER - SCISSORS                      ║");
        System.out.println("║                                                       ║");
        System.out.println("║          The Ultimate Challenge                       ║");
        System.out.println("║                                                       ║");
        System.out.println("║          By Michael Semera                            ║");
        System.out.println("║                                                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        System.out.println(ANSI_RESET);
        pause(800);
    }
    
    private void displayMainMenu() {
        System.out.println("\n" + ANSI_BOLD + "═══ MAIN MENU ═══" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "1. Quick Match" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + "2. Best of Series" + ANSI_RESET);
        System.out.println(ANSI_BLUE + "3. Change Difficulty" + ANSI_RESET);
        System.out.println(ANSI_PURPLE + "4. View Statistics" + ANSI_RESET);
        System.out.println(ANSI_RED + "5. Exit" + ANSI_RESET);
        System.out.print("\nEnter your choice (1-5): ");
    }
    
    private void playQuickMatch() {
        engine.setSingleRound();
        System.out.println("\n" + ANSI_CYAN + "=== QUICK MATCH ===" + ANSI_RESET);
        System.out.println("Difficulty: " + ANSI_BOLD + engine.getCurrentDifficulty().getName() + ANSI_RESET);
        System.out.println();
        
        playRound();
        
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void playBestOfSeries() {
        System.out.println("\n" + ANSI_CYAN + "=== BEST OF SERIES ===" + ANSI_RESET);
        System.out.print("Enter number of rounds (3, 5, 7, or 9): ");
        
        int rounds;
        while (true) {
            try {
                rounds = Integer.parseInt(scanner.nextLine());
                if (rounds == 3 || rounds == 5 || rounds == 7 || rounds == 9) {
                    break;
                } else {
                    System.out.print("Please enter 3, 5, 7, or 9: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
        
        engine.setBestOfSeries(rounds);
        engine.reset();
        
        System.out.println("\nBest of " + rounds + " - First to " + engine.getTargetWins() + " wins!");
        System.out.println("Difficulty: " + ANSI_BOLD + engine.getCurrentDifficulty().getName() + ANSI_RESET);
        System.out.println();
        
        while (!engine.isSeriesComplete()) {
            playRound();
            
            if (!engine.isSeriesComplete()) {
                System.out.print("\nPress Enter for next round...");
                scanner.nextLine();
                System.out.println();
            }
        }
        
        displaySeriesResult();
        
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void playRound() {
        System.out.println(ANSI_BOLD + "Make your choice:" + ANSI_RESET);
        System.out.println("1. " + Choice.ROCK.getEmoji() + "  Rock");
        System.out.println("2. " + Choice.PAPER.getEmoji() + "  Paper");
        System.out.println("3. " + Choice.SCISSORS.getEmoji() + "  Scissors");
        System.out.print("\nYour choice (1-3): ");
        
        int choiceNum = getMenuChoice(1, 3);
        Choice playerChoice = Choice.values()[choiceNum - 1];
        
        System.out.println("\n" + ANSI_YELLOW + "You chose: " + playerChoice.getEmoji() + " " + 
                         playerChoice.getName() + ANSI_RESET);
        
        // Dramatic pause
        System.out.print("AI is thinking");
        for (int i = 0; i < 3; i++) {
            pause(400);
            System.out.print(".");
        }
        System.out.println();
        
        RoundResult result = engine.playRound(playerChoice);
        
        System.out.println(ANSI_CYAN + "AI chose: " + result.getAIChoice().getEmoji() + " " + 
                         result.getAIChoice().getName() + ANSI_RESET);
        System.out.println();
        
        // Display result with colour
        String resultMsg = result.getResultMessage();
        String colour = switch (result.getResult()) {
            case WIN -> ANSI_GREEN;
            case LOSS -> ANSI_RED;
            case DRAW -> ANSI_YELLOW;
        };
        
        System.out.println(ANSI_BOLD + colour + resultMsg + ANSI_RESET);
        
        // Display current score
        GameStatistics stats = engine.getStatistics();
        System.out.println("\n" + ANSI_BOLD + "Score:" + ANSI_RESET);
        System.out.println("Player: " + ANSI_GREEN + stats.getWins() + ANSI_RESET + 
                         " | AI: " + ANSI_RED + stats.getLosses() + ANSI_RESET + 
                         " | Draws: " + ANSI_YELLOW + stats.getDraws() + ANSI_RESET);
    }
    
    private void changeDifficulty() {
        System.out.println("\n" + ANSI_CYAN + "=== DIFFICULTY SELECTION ===" + ANSI_RESET);
        System.out.println();
        
        Difficulty[] difficulties = Difficulty.values();
        for (int i = 0; i < difficulties.length; i++) {
            String colour = switch (i) {
                case 0 -> ANSI_GREEN;
                case 1 -> ANSI_YELLOW;
                case 2 -> ANSI_BLUE;
                case 3 -> ANSI_PURPLE;
                case 4 -> ANSI_RED;
                default -> ANSI_RESET;
            };
            
            System.out.println(colour + (i + 1) + ". " + difficulties[i].getName() + ANSI_RESET);
            System.out.println("   " + difficulties[i].getDescription());
            System.out.println();
        }
        
        System.out.print("Select difficulty (1-5): ");
        int choice = getMenuChoice(1, 5);
        
        engine.setDifficulty(difficulties[choice - 1]);
        System.out.println(ANSI_GREEN + "\n✓ Difficulty set to: " + 
                         difficulties[choice - 1].getName() + ANSI_RESET);
        
        pause(1000);
    }
    
    private void displayStatistics() {
        GameStatistics stats = engine.getStatistics();
        
        System.out.println("\n" + ANSI_CYAN + ANSI_BOLD);
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║                   GAME STATISTICS                     ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        System.out.println(ANSI_RESET);
        
        System.out.println(ANSI_BOLD + "Overall Performance:" + ANSI_RESET);
        System.out.println("Total Rounds: " + stats.getTotalRounds());
        System.out.println("Wins: " + ANSI_GREEN + stats.getWins() + ANSI_RESET);
        System.out.println("Losses: " + ANSI_RED + stats.getLosses() + ANSI_RESET);
        System.out.println("Draws: " + ANSI_YELLOW + stats.getDraws() + ANSI_RESET);
        System.out.println("Win Rate: " + ANSI_BOLD + String.format("%.1f%%", stats.getWinRate()) + ANSI_RESET);
        System.out.println();
        
        System.out.println(ANSI_BOLD + "Streaks:" + ANSI_RESET);
        System.out.println("Current Streak: " + stats.getCurrentStreak());
        System.out.println("Longest Win Streak: " + ANSI_GREEN + stats.getLongestWinStreak() + ANSI_RESET);
        System.out.println("Longest Loss Streak: " + ANSI_RED + stats.getLongestLossStreak() + ANSI_RESET);
        System.out.println();
        
        System.out.println(ANSI_BOLD + "Your Choice Distribution:" + ANSI_RESET);
        Map<Choice, Integer> playerChoices = stats.getPlayerChoiceCount();
        for (Choice choice : Choice.values()) {
            int count = playerChoices.get(choice);
            if (stats.getTotalRounds() > 0) {
                double percentage = (double) count / stats.getTotalRounds() * 100;
                System.out.printf("%s %s: %d (%.1f%%)%n", 
                    choice.getEmoji(), choice.getName(), count, percentage);
            }
        }
        
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void displaySeriesResult() {
        String winner = engine.getSeriesWinner();
        GameStatistics stats = engine.getStatistics();
        
        System.out.println("\n" + ANSI_BOLD + ANSI_CYAN);
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║                 SERIES COMPLETE!                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        System.out.println(ANSI_RESET);
        
        if (winner.equals("Player")) {
            System.out.println(ANSI_GREEN + ANSI_BOLD + "🎉 CONGRATULATIONS! YOU WIN THE SERIES! 🎉" + ANSI_RESET);
        } else {
            System.out.println(ANSI_RED + ANSI_BOLD + "💔 AI WINS THE SERIES. BETTER LUCK NEXT TIME! 💔" + ANSI_RESET);
        }
        
        System.out.println("\n" + ANSI_BOLD + "Final Score:" + ANSI_RESET);
        System.out.println("Player: " + ANSI_GREEN + stats.getWins() + ANSI_RESET);
        System.out.println("AI: " + ANSI_RED + stats.getLosses() + ANSI_RESET);
        System.out.println("Draws: " + ANSI_YELLOW + stats.getDraws() + ANSI_RESET);
    }
    
    private void displayGoodbye() {
        clearScreen();
        System.out.println(ANSI_CYAN + ANSI_BOLD);
        System.out.println("\n");
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║                                                       ║");
        System.out.println("║            Thanks for playing!                        ║");
        System.out.println("║                                                       ║");
        System.out.println("║            Created by Michael Semera                  ║");
        System.out.println("║                                                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        System.out.println(ANSI_RESET);
    }
    
    private int getMenuChoice(int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    private void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // If clearing fails, just add newlines
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
    
    private void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public static void main(String[] args) {
        ConsoleGame game = new ConsoleGame();
        game.start();
    }
}

/**
 * GUI version using Swing
 */
public class GUIGame extends JFrame {
    private final GameEngine engine;
    private JLabel titleLabel;
    private JLabel scoreLabel;
    private JLabel statusLabel;
    private JLabel playerChoiceLabel;
    private JLabel aiChoiceLabel;
    private JButton rockButton;
    private JButton paperButton;
    private JButton scissorsButton;
    private JButton resetButton;
    private JButton statsButton;
    private JComboBox<Difficulty> difficultyCombo;
    private JPanel gamePanel;
    
    public GUIGame() {
        this.engine = new GameEngine();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Rock-Paper-Scissors - By Michael Semera");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(45, 52, 54));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Top panel - Title and difficulty
        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // Center panel - Game area
        gamePanel = createGamePanel();
        mainPanel.add(gamePanel, BorderLayout.CENTER);
        
        // Bottom panel - Buttons
        JPanel bottomPanel = createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private JPanel createTopPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(45, 52, 54));
        
        // Title
        titleLabel = new JLabel("ROCK - PAPER - SCISSORS", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(255, 255, 255));
        
        // Difficulty selector
        JPanel difficultyPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        difficultyPanel.setBackground(new Color(45, 52, 54));
        
        JLabel diffLabel = new JLabel("Difficulty:");
        diffLabel.setForeground(Color.WHITE);
        diffLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        difficultyCombo = new JComboBox<>(Difficulty.values());
        difficultyCombo.setSelectedItem(engine.getCurrentDifficulty());
        difficultyCombo.addActionListener(e -> {
            Difficulty selected = (Difficulty) difficultyCombo.getSelectedItem();
            engine.setDifficulty(selected);
            updateStatus("Difficulty changed to " + selected.getName());
        });
        
        difficultyPanel.add(diffLabel);
        difficultyPanel.add(difficultyCombo);
        
        panel.add(titleLabel, BorderLayout.CENTER);
        panel.add(difficultyPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createGamePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBackground(new Color(45, 52, 54));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Score panel
        scoreLabel = new JLabel("Wins: 0 | Losses: 0 | Draws: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scoreLabel.setForeground(new Color(255, 255, 255));
        
        // Choices panel
        JPanel choicesPanel = new JPanel(new GridLayout(1, 3, 30, 0));
        choicesPanel.setBackground(new Color(45, 52, 54));
        
        // Player choice
        JPanel playerPanel = createChoicePanel("You", new Color(52, 152, 219));
        playerChoiceLabel = (JLabel) playerPanel.getComponent(1);
        
        // VS label
        JLabel vsLabel = new JLabel("VS", SwingConstants.CENTER);
        vsLabel.setFont(new Font("Arial", Font.BOLD, 48));
        vsLabel.setForeground(new Color(241, 196, 15));
        
        // AI choice
        JPanel aiPanel = createChoicePanel("AI", new Color(231, 76, 60));
        aiChoiceLabel = (JLabel) aiPanel.getComponent(1);
        
        choicesPanel.add(playerPanel);
        choicesPanel.add(vsLabel);
        choicesPanel.add(aiPanel);
        
        // Status label
        statusLabel = new JLabel("Make your choice!", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setForeground(new Color(255, 255, 255));
        
        panel.add(scoreLabel, BorderLayout.NORTH);
        panel.add(choicesPanel, BorderLayout.CENTER);
        panel.add(statusLabel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createChoicePanel(String label, Color colour) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(45, 52, 54));
        
        JLabel nameLabel = new JLabel(label, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 24));
        nameLabel.setForeground(colour);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel choiceLabel = new JLabel("?", SwingConstants.CENTER);
        choiceLabel.setFont(new Font("Arial", Font.PLAIN, 72));
        choiceLabel.setForeground(Color.WHITE);
        choiceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(nameLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(choiceLabel);
        
        return panel;
    }
    
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 3, 10, 10));
        panel.setBackground(new Color(45, 52, 54));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        // Choice buttons
        rockButton = createChoiceButton(Choice.ROCK);
        paperButton = createChoiceButton(Choice.PAPER);
        scissorsButton = createChoiceButton(Choice.SCISSORS);
        
        // Control buttons
        resetButton = createControlButton("New Game", new Color(52, 152, 219));
        resetButton.addActionListener(e -> resetGame());
        
        statsButton = createControlButton("Statistics", new Color(155, 89, 182));
        statsButton.addActionListener(e -> showStatistics());
        
        JButton exitButton = createControlButton("Exit", new Color(231, 76, 60));
        exitButton.addActionListener(e -> System.exit(0));
        
        panel.add(rockButton);
        panel.add(paperButton);
        panel.add(scissorsButton);
        panel.add(resetButton);
        panel.add(statsButton);
        panel.add(exitButton);
        
        return panel;
    }
    
    private JButton createChoiceButton(Choice choice) {
        JButton button = new JButton(choice.getEmoji() + " " + choice.getName());
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(new Color(46, 204, 113));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addActionListener(e -> playRound(choice));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(39, 174, 96));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(46, 204, 113));
            }
        });
        
        return button;
    }
    
    private JButton createControlButton(String text, Color colour) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(colour);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void playRound(Choice playerChoice) {
        // Disable buttons during animation
        setButtonsEnabled(false);
        
        // Show player choice
        playerChoiceLabel.setText(playerChoice.getEmoji());
        aiChoiceLabel.setText("?");
        updateStatus("AI is thinking...");
        
        // Animate AI thinking
        Timer timer = new Timer(300, null);
        final int[] countdown = {3};
        
        timer.addActionListener(e -> {
            countdown[0]--;
            if (countdown[0] <= 0) {
                timer.stop();
                
                // Make AI choice and show result
                RoundResult result = engine.playRound(playerChoice);
                aiChoiceLabel.setText(result.getAIChoice().getEmoji());
                updateStatus(result.getResultMessage());
                updateScore();
                
                // Re-enable buttons
                setButtonsEnabled(true);
                
                // Check for series completion
                if (engine.isSeriesComplete()) {
                    showSeriesResult();
                }
            }
        });
        
        timer.start();
    }
    
    private void updateScore() {
        GameStatistics stats = engine.getStatistics();
        scoreLabel.setText(String.format("Wins: %d | Losses: %d | Draws: %d",
            stats.getWins(), stats.getLosses(), stats.getDraws()));
    }
    
    private void updateStatus(String message) {
        statusLabel.setText(message);
    }
    
    private void setButtonsEnabled(boolean enabled) {
        rockButton.setEnabled(enabled);
        paperButton.setEnabled(enabled);
        scissorsButton.setEnabled(enabled);
    }
    
    private void resetGame() {
        int result = JOptionPane.showConfirmDialog(this,
            "Reset the game? Current statistics will be cleared.",
            "Confirm Reset",
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            engine.reset();
            playerChoiceLabel.setText("?");
            aiChoiceLabel.setText("?");
            updateScore();
            updateStatus("Game reset! Make your choice.");
        }
    }
    
    private void showStatistics() {
        GameStatistics stats = engine.getStatistics();
        
        StringBuilder message = new StringBuilder();
        message.append(String.format("Total Rounds: %d%n", stats.getTotalRounds()));
        message.append(String.format("Wins: %d%n", stats.getWins()));
        message.append(String.format("Losses: %d%n", stats.getLosses()));
        message.append(String.format("Draws: %d%n", stats.getDraws()));
        message.append(String.format("Win Rate: %.1f%%%n%n", stats.getWinRate()));
        message.append(String.format("Longest Win Streak: %d%n", stats.getLongestWinStreak()));
        message.append(String.format("Longest Loss Streak: %d%n", stats.getLongestLossStreak()));
        
        JOptionPane.showMessageDialog(this, message.toString(),
            "Game Statistics", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showSeriesResult() {
        String winner = engine.getSeriesWinner();
        String message = winner.equals("Player") ?
            "🎉 Congratulations! You won the series!" :
            "💔 AI won the series. Better luck next time!";
        
        JOptionPane.showMessageDialog(this, message,
            "Series Complete", JOptionPane.INFORMATION_MESSAGE);
        
        resetGame();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUIGame());
    }
}