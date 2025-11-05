package com.michaelsemera.rockpaperscissors;

import java.util.*;

/**
 * Rock-Paper-Scissors Game with 5 Difficulty Levels
 * 
 * @author Michael Semera
 * @version 1.0
 * 
 * A comprehensive implementation featuring:
 * - Five AI difficulty levels (Easy to Impossible)
 * - Advanced AI strategies
 * - Score tracking and statistics
 * - Best-of series support
 * - Pattern recognition
 * - Adaptive AI
 * 
 * UK Settings: British English spelling throughout
 */

/**
 * Game choice enumeration
 */
enum Choice {
    ROCK("Rock", "✊"),
    PAPER("Paper", "✋"),
    SCISSORS("Scissors", "✌");
    
    private final String name;
    private final String emoji;
    
    Choice(String name, String emoji) {
        this.name = name;
        this.emoji = emoji;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmoji() {
        return emoji;
    }
    
    /**
     * Determine winner between two choices
     * @return 1 if this wins, -1 if other wins, 0 if draw
     */
    public int compareTo(Choice other) {
        if (this == other) return 0;
        
        switch (this) {
            case ROCK:
                return other == SCISSORS ? 1 : -1;
            case PAPER:
                return other == ROCK ? 1 : -1;
            case SCISSORS:
                return other == PAPER ? 1 : -1;
            default:
                return 0;
        }
    }
    
    /**
     * Get the choice that beats this one
     */
    public Choice getCounterChoice() {
        switch (this) {
            case ROCK: return PAPER;
            case PAPER: return SCISSORS;
            case SCISSORS: return ROCK;
            default: return ROCK;
        }
    }
    
    /**
     * Get the choice that loses to this one
     */
    public Choice getBeatenChoice() {
        switch (this) {
            case ROCK: return SCISSORS;
            case PAPER: return ROCK;
            case SCISSORS: return PAPER;
            default: return ROCK;
        }
    }
}

/**
 * Difficulty level enumeration
 */
enum Difficulty {
    EASY("Easy", "Random choices, perfect for beginners"),
    MEDIUM("Medium", "Slight pattern recognition"),
    HARD("Hard", "Advanced pattern analysis"),
    EXPERT("Expert", "Adaptive strategy with counter-play"),
    IMPOSSIBLE("Impossible", "Predictive AI with psychological analysis");
    
    private final String name;
    private final String description;
    
    Difficulty(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
}

/**
 * Game result enumeration
 */
enum Result {
    WIN, LOSS, DRAW
}

/**
 * Game statistics tracker
 */
class GameStatistics {
    private int wins;
    private int losses;
    private int draws;
    private int totalRounds;
    private int currentStreak;
    private int longestWinStreak;
    private int longestLossStreak;
    private Map<Choice, Integer> playerChoiceCount;
    private Map<Choice, Integer> aiChoiceCount;
    private List<Result> recentResults;
    
    public GameStatistics() {
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
        this.totalRounds = 0;
        this.currentStreak = 0;
        this.longestWinStreak = 0;
        this.longestLossStreak = 0;
        this.playerChoiceCount = new HashMap<>();
        this.aiChoiceCount = new HashMap<>();
        this.recentResults = new ArrayList<>();
        
        // Initialise choice counts
        for (Choice choice : Choice.values()) {
            playerChoiceCount.put(choice, 0);
            aiChoiceCount.put(choice, 0);
        }
    }
    
    public void recordRound(Choice playerChoice, Choice aiChoice, Result result) {
        totalRounds++;
        
        // Update counts
        playerChoiceCount.put(playerChoice, playerChoiceCount.get(playerChoice) + 1);
        aiChoiceCount.put(aiChoice, aiChoiceCount.get(aiChoice) + 1);
        
        // Update results
        switch (result) {
            case WIN:
                wins++;
                currentStreak = (currentStreak >= 0) ? currentStreak + 1 : 1;
                longestWinStreak = Math.max(longestWinStreak, currentStreak);
                break;
            case LOSS:
                losses++;
                currentStreak = (currentStreak <= 0) ? currentStreak - 1 : -1;
                longestLossStreak = Math.max(longestLossStreak, Math.abs(currentStreak));
                break;
            case DRAW:
                draws++;
                currentStreak = 0;
                break;
        }
        
        // Keep last 20 results for pattern analysis
        recentResults.add(result);
        if (recentResults.size() > 20) {
            recentResults.remove(0);
        }
    }
    
    public int getWins() { return wins; }
    public int getLosses() { return losses; }
    public int getDraws() { return draws; }
    public int getTotalRounds() { return totalRounds; }
    public int getCurrentStreak() { return currentStreak; }
    public int getLongestWinStreak() { return longestWinStreak; }
    public int getLongestLossStreak() { return longestLossStreak; }
    
    public double getWinRate() {
        if (totalRounds == 0) return 0.0;
        return (double) wins / totalRounds * 100;
    }
    
    public Map<Choice, Integer> getPlayerChoiceCount() {
        return new HashMap<>(playerChoiceCount);
    }
    
    public Map<Choice, Integer> getAIChoiceCount() {
        return new HashMap<>(aiChoiceCount);
    }
    
    public List<Result> getRecentResults() {
        return new ArrayList<>(recentResults);
    }
    
    public Choice getMostFrequentPlayerChoice() {
        return playerChoiceCount.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(Choice.ROCK);
    }
    
    public void reset() {
        wins = 0;
        losses = 0;
        draws = 0;
        totalRounds = 0;
        currentStreak = 0;
        longestWinStreak = 0;
        longestLossStreak = 0;
        playerChoiceCount.clear();
        aiChoiceCount.clear();
        recentResults.clear();
        
        for (Choice choice : Choice.values()) {
            playerChoiceCount.put(choice, 0);
            aiChoiceCount.put(choice, 0);
        }
    }
}

/**
 * AI Player with multiple difficulty levels
 */
class AIPlayer {
    private final Difficulty difficulty;
    private final Random random;
    private final List<Choice> playerHistory;
    private final List<Choice> aiHistory;
    private int roundCount;
    
    public AIPlayer(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.random = new Random();
        this.playerHistory = new ArrayList<>();
        this.aiHistory = new ArrayList<>();
        this.roundCount = 0;
    }
    
    /**
     * Make AI choice based on difficulty level
     */
    public Choice makeChoice() {
        roundCount++;
        
        Choice aiChoice;
        
        switch (difficulty) {
            case EASY:
                aiChoice = makeEasyChoice();
                break;
            case MEDIUM:
                aiChoice = makeMediumChoice();
                break;
            case HARD:
                aiChoice = makeHardChoice();
                break;
            case EXPERT:
                aiChoice = makeExpertChoice();
                break;
            case IMPOSSIBLE:
                aiChoice = makeImpossibleChoice();
                break;
            default:
                aiChoice = makeRandomChoice();
        }
        
        aiHistory.add(aiChoice);
        return aiChoice;
    }
    
    /**
     * Record player's choice for pattern analysis
     */
    public void recordPlayerChoice(Choice playerChoice) {
        playerHistory.add(playerChoice);
    }
    
    /**
     * Easy: Pure random choice
     */
    private Choice makeEasyChoice() {
        return makeRandomChoice();
    }
    
    /**
     * Medium: Slight pattern recognition (20% of the time)
     */
    private Choice makeMediumChoice() {
        if (playerHistory.size() < 2 || random.nextDouble() > 0.2) {
            return makeRandomChoice();
        }
        
        // Counter the player's most recent choice
        Choice lastPlayerChoice = playerHistory.get(playerHistory.size() - 1);
        return lastPlayerChoice.getCounterChoice();
    }
    
    /**
     * Hard: Pattern analysis and frequency-based prediction
     */
    private Choice makeHardChoice() {
        if (playerHistory.size() < 5) {
            return makeRandomChoice();
        }
        
        // Analyze player's choice frequency
        Map<Choice, Integer> frequency = new HashMap<>();
        for (Choice choice : Choice.values()) {
            frequency.put(choice, 0);
        }
        
        // Count recent choices (last 5)
        int start = Math.max(0, playerHistory.size() - 5);
        for (int i = start; i < playerHistory.size(); i++) {
            Choice choice = playerHistory.get(i);
            frequency.put(choice, frequency.get(choice) + 1);
        }
        
        // Predict most frequent choice and counter it
        Choice predictedChoice = frequency.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(Choice.ROCK);
        
        return predictedChoice.getCounterChoice();
    }
    
    /**
     * Expert: Adaptive strategy with pattern sequences
     */
    private Choice makeExpertChoice() {
        if (playerHistory.size() < 3) {
            return makeRandomChoice();
        }
        
        // Look for patterns in player's last 3 choices
        Choice[] lastThree = {
            playerHistory.get(playerHistory.size() - 3),
            playerHistory.get(playerHistory.size() - 2),
            playerHistory.get(playerHistory.size() - 1)
        };
        
        // Check if player is cycling
        if (lastThree[0] == Choice.ROCK && lastThree[1] == Choice.PAPER && lastThree[2] == Choice.SCISSORS) {
            return Choice.ROCK.getCounterChoice(); // Predict Rock next
        }
        
        // Check if player is repeating
        if (lastThree[0] == lastThree[1] && lastThree[1] == lastThree[2]) {
            // Player likes this choice, counter it
            return lastThree[2].getCounterChoice();
        }
        
        // Check if player alternates
        if (lastThree[0] != lastThree[1] && lastThree[1] != lastThree[2]) {
            // Predict next in cycle
            for (Choice choice : Choice.values()) {
                if (choice != lastThree[1] && choice != lastThree[2]) {
                    return choice.getCounterChoice();
                }
            }
        }
        
        // Default to hard strategy
        return makeHardChoice();
    }
    
    /**
     * Impossible: Predictive AI with psychological analysis
     */
    private Choice makeImpossibleChoice() {
        if (playerHistory.size() < 10) {
            return makeExpertChoice();
        }
        
        // Advanced pattern recognition
        // 1. Analyze win/loss patterns
        Map<Choice, Integer> choicesAfterLoss = new HashMap<>();
        Map<Choice, Integer> choicesAfterWin = new HashMap<>();
        
        for (Choice choice : Choice.values()) {
            choicesAfterLoss.put(choice, 0);
            choicesAfterWin.put(choice, 0);
        }
        
        // Analyze what player does after winning/losing
        for (int i = 1; i < playerHistory.size(); i++) {
            Choice prevPlayer = playerHistory.get(i - 1);
            Choice prevAI = aiHistory.get(i - 1);
            Choice currentPlayer = playerHistory.get(i);
            
            int result = prevPlayer.compareTo(prevAI);
            if (result > 0) {
                // Player won last round
                choicesAfterWin.put(currentPlayer, choicesAfterWin.get(currentPlayer) + 1);
            } else if (result < 0) {
                // Player lost last round
                choicesAfterLoss.put(currentPlayer, choicesAfterLoss.get(currentPlayer) + 1);
            }
        }
        
        // Determine player's likely next move based on last result
        if (!playerHistory.isEmpty() && !aiHistory.isEmpty()) {
            Choice lastPlayer = playerHistory.get(playerHistory.size() - 1);
            Choice lastAI = aiHistory.get(aiHistory.size() - 1);
            int lastResult = lastPlayer.compareTo(lastAI);
            
            Choice predictedChoice;
            if (lastResult > 0) {
                // Player won, predict based on choicesAfterWin
                predictedChoice = choicesAfterWin.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(makeRandomChoice());
            } else if (lastResult < 0) {
                // Player lost, predict based on choicesAfterLoss
                predictedChoice = choicesAfterLoss.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(makeRandomChoice());
            } else {
                // Draw, use expert strategy
                return makeExpertChoice();
            }
            
            // Counter the predicted choice with 85% probability
            if (random.nextDouble() < 0.85) {
                return predictedChoice.getCounterChoice();
            }
        }
        
        return makeExpertChoice();
    }
    
    /**
     * Generate random choice
     */
    private Choice makeRandomChoice() {
        Choice[] choices = Choice.values();
        return choices[random.nextInt(choices.length)];
    }
    
    public void reset() {
        playerHistory.clear();
        aiHistory.clear();
        roundCount = 0;
    }
}

/**
 * Core game engine
 */
class GameEngine {
    private AIPlayer aiPlayer;
    private GameStatistics statistics;
    private Difficulty currentDifficulty;
    private int targetWins;
    private boolean isBestOfSeries;
    
    public GameEngine() {
        this.statistics = new GameStatistics();
        this.currentDifficulty = Difficulty.MEDIUM;
        this.aiPlayer = new AIPlayer(currentDifficulty);
        this.targetWins = 3;
        this.isBestOfSeries = false;
    }
    
    public void setDifficulty(Difficulty difficulty) {
        this.currentDifficulty = difficulty;
        this.aiPlayer = new AIPlayer(difficulty);
        reset();
    }
    
    public void setBestOfSeries(int rounds) {
        this.isBestOfSeries = true;
        this.targetWins = (rounds / 2) + 1;
    }
    
    public void setSingleRound() {
        this.isBestOfSeries = false;
    }
    
    /**
     * Play a single round
     */
    public RoundResult playRound(Choice playerChoice) {
        Choice aiChoice = aiPlayer.makeChoice();
        aiPlayer.recordPlayerChoice(playerChoice);
        
        int comparison = playerChoice.compareTo(aiChoice);
        Result result;
        
        if (comparison > 0) {
            result = Result.WIN;
        } else if (comparison < 0) {
            result = Result.LOSS;
        } else {
            result = Result.DRAW;
        }
        
        statistics.recordRound(playerChoice, aiChoice, result);
        
        return new RoundResult(playerChoice, aiChoice, result);
    }
    
    /**
     * Check if series is complete
     */
    public boolean isSeriesComplete() {
        if (!isBestOfSeries) return false;
        return statistics.getWins() >= targetWins || statistics.getLosses() >= targetWins;
    }
    
    /**
     * Get series winner
     */
    public String getSeriesWinner() {
        if (statistics.getWins() >= targetWins) {
            return "Player";
        } else if (statistics.getLosses() >= targetWins) {
            return "AI";
        }
        return "Incomplete";
    }
    
    public GameStatistics getStatistics() {
        return statistics;
    }
    
    public Difficulty getCurrentDifficulty() {
        return currentDifficulty;
    }
    
    public int getTargetWins() {
        return targetWins;
    }
    
    public boolean isBestOfSeries() {
        return isBestOfSeries;
    }
    
    public void reset() {
        statistics.reset();
        aiPlayer.reset();
    }
}

/**
 * Result of a single round
 */
class RoundResult {
    private final Choice playerChoice;
    private final Choice aiChoice;
    private final Result result;
    
    public RoundResult(Choice playerChoice, Choice aiChoice, Result result) {
        this.playerChoice = playerChoice;
        this.aiChoice = aiChoice;
        this.result = result;
    }
    
    public Choice getPlayerChoice() {
        return playerChoice;
    }
    
    public Choice getAIChoice() {
        return aiChoice;
    }
    
    public Result getResult() {
        return result;
    }
    
    public String getResultMessage() {
        switch (result) {
            case WIN:
                return String.format("%s beats %s - You win!", 
                    playerChoice.getName(), aiChoice.getName());
            case LOSS:
                return String.format("%s beats %s - AI wins!", 
                    aiChoice.getName(), playerChoice.getName());
            case DRAW:
                return String.format("Both chose %s - It's a draw!", 
                    playerChoice.getName());
            default:
                return "Unknown result";
        }
    }
}