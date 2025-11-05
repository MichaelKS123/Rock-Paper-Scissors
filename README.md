# Rock-Paper-Scissors 🎮

**The Ultimate Challenge with AI Opponents**

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/technologies/javase-downloads.html)
[![Swing](https://img.shields.io/badge/GUI-Swing-blue.svg)]()
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

*By Michael Semera*

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Installation](#installation)
- [How to Play](#how-to-play)
- [Difficulty Levels](#difficulty-levels)
- [AI Algorithms](#ai-algorithms)
- [Screenshots](#screenshots)
- [Project Structure](#project-structure)
- [Code Architecture](#code-architecture)
- [Statistics & Scoring](#statistics--scoring)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [License](#license)
- [Contact](#contact)

---

## 🎯 Overview

**Rock-Paper-Scissors** is a sophisticated implementation of the classic hand game featuring five intelligent AI difficulty levels, comprehensive statistics tracking, and both console and GUI interfaces. Built with modern Java, it demonstrates advanced programming concepts including pattern recognition, adaptive AI, and clean object-oriented design.

### Why This Project Stands Out

- 🤖 **Five AI Levels**: From random Easy to predictive Impossible
- 📊 **Advanced Statistics**: Win rates, streaks, pattern analysis
- 🎨 **Dual Interface**: Both console and beautiful GUI
- 🧠 **Adaptive AI**: Learns your patterns and predicts moves
- 🏆 **Best-of Series**: Play tournaments with scoring
- 🇬🇧 **UK Standards**: British English spelling throughout
- 💯 **Clean Code**: Professional, maintainable architecture

---

## ✨ Features

### Core Gameplay

**Multiple Play Modes**
- Quick Match: Single round games
- Best-of Series: 3, 5, 7, or 9 round tournaments
- Continuous Play: Unlimited rounds with running statistics

**Five Difficulty Levels**
1. **Easy**: Pure random choices
2. **Medium**: Basic pattern recognition (20% prediction)
3. **Hard**: Frequency analysis of your last 5 moves
4. **Expert**: Pattern sequences and cycle detection
5. **Impossible**: Psychological analysis and win/loss tracking

**Comprehensive Statistics**
- Total rounds played
- Wins, losses, and draws
- Win rate percentage
- Current streak tracking
- Longest win/loss streaks
- Choice distribution analysis
- Recent result patterns

### User Interfaces

**Console Version**
- ANSI colour-coded output
- Clear menu system
- Dramatic animations
- Cross-platform compatible
- Keyboard-driven navigation

**GUI Version**
- Modern Swing interface
- Beautiful colour scheme
- Smooth animations
- Mouse-driven controls
- Intuitive layout

---

## 🚀 Installation

### Prerequisites

**Required:**
- Java Development Kit (JDK) 17 or higher
- Terminal/Command Prompt (for console version)

**Verify Installation:**
```bash
java -version  # Should show Java 17+
javac -version # Should show Java 17+
```

### Clone Repository

```bash
git clone https://github.com/yourusername/rock-paper-scissors.git
cd rock-paper-scissors
```

### Compilation

**Compile All Files:**
```bash
javac com/michaelsemera/rockpaperscissors/*.java
```

**Or Compile Individually:**
```bash
# Console version
javac com/michaelsemera/rockpaperscissors/ConsoleGame.java

# GUI version
javac com/michaelsemera/rockpaperscissors/GUIGame.java
```

### Running the Game

**Console Version:**
```bash
java com.michaelsemera.rockpaperscissors.ConsoleGame
```

**GUI Version:**
```bash
java com.michaelsemera.rockpaperscissors.GUIGame
```

**Alternative (from IDE):**
- Open project in IntelliJ IDEA, Eclipse, or VS Code
- Right-click on `ConsoleGame.java` or `GUIGame.java`
- Select "Run"

---

## 🎮 How to Play

### Console Version

1. **Start Game**
   ```
   java com.michaelsemera.rockpaperscissors.ConsoleGame
   ```

2. **Main Menu Options**
   - **1. Quick Match**: Play single rounds
   - **2. Best of Series**: Tournament mode (3, 5, 7, or 9 rounds)
   - **3. Change Difficulty**: Select AI intelligence level
   - **4. View Statistics**: See your performance data
   - **5. Exit**: Quit the game

3. **Make Your Choice**
   - Press `1` for ✊ Rock
   - Press `2` for ✋ Paper
   - Press `3` for ✌ Scissors

4. **View Results**
   - See AI's choice
   - View round outcome
   - Check updated scores

### GUI Version

1. **Launch GUI**
   ```
   java com.michaelsemera.rockpaperscissors.GUIGame
   ```

2. **Select Difficulty**
   - Use dropdown menu in top-right corner
   - Choose from Easy to Impossible

3. **Play**
   - Click Rock, Paper, or Scissors button
   - Watch AI thinking animation
   - See results displayed

4. **Manage Game**
   - **New Game**: Reset statistics
   - **Statistics**: View detailed stats
   - **Exit**: Close application

---

## 🎓 Difficulty Levels

### 1. Easy (Random)
**Algorithm:** Pure randomization
```java
return Choice.values()[random.nextInt(3)];
```

**Characteristics:**
- Completely unpredictable
- No pattern learning
- 33.3% win probability for each choice
- Perfect for beginners
- No strategic play

**Expected Win Rate:** ~33% (random chance)

### 2. Medium (Basic Pattern Recognition)
**Algorithm:** Occasional counter to last move
```java
if (playerHistory.size() >= 2 && random.nextDouble() <= 0.2) {
    return lastPlayerChoice.getCounterChoice();
}
return makeRandomChoice();
```

**Characteristics:**
- 20% prediction rate
- Counters your last choice
- Mostly random choices
- Slight adaptation

**Expected Win Rate:** ~28-30%

### 3. Hard (Frequency Analysis)
**Algorithm:** Analyzes last 5 moves for patterns
```java
// Count frequency of each choice in recent history
Map<Choice, Integer> frequency = analyzeLastN(5);
Choice predicted = getMostFrequent(frequency);
return predicted.getCounterChoice();
```

**Characteristics:**
- Tracks your last 5 moves
- Predicts most frequent choice
- Counters your tendencies
- Medium-term pattern recognition

**Expected Win Rate:** ~25-28%

### 4. Expert (Pattern Sequences)
**Algorithm:** Detects cycling and repetition
```java
// Detects patterns like:
// - Cycling: R → P → S → R...
// - Repeating: R → R → R...
// - Alternating: R → P → R → P...
if (detectCycle()) return counterCycle();
if (detectRepetition()) return counterRepetition();
return makeHardChoice();
```

**Characteristics:**
- Analyzes 3-move sequences
- Detects cycling patterns
- Recognizes repetition
- Counters alternation
- Adaptive strategy

**Expected Win Rate:** ~20-25%

### 5. Impossible (Psychological Analysis)
**Algorithm:** Win/loss behaviour tracking
```java
// Tracks what you do after winning/losing
Map<Choice, Integer> choicesAfterWin = {};
Map<Choice, Integer> choicesAfterLoss = {};

if (lastRoundWon()) {
    predicted = getMostFrequentAfterWin();
} else {
    predicted = getMostFrequentAfterLoss();
}

return predicted.getCounterChoice(); // 85% of the time
```

**Characteristics:**
- Analyzes psychological patterns
- Tracks post-win behaviour
- Tracks post-loss behaviour
- 85% counter-prediction rate
- Long-term learning (10+ rounds)
- Extremely difficult to beat

**Expected Win Rate:** ~15-20% (very challenging!)

---

## 🧠 AI Algorithms

### Pattern Recognition Engine

**Frequency Analysis:**
```java
Map<Choice, Integer> analyzeFrequency(List<Choice> history, int lastN) {
    Map<Choice, Integer> freq = new HashMap<>();
    int start = Math.max(0, history.size() - lastN);
    
    for (int i = start; i < history.size(); i++) {
        Choice c = history.get(i);
        freq.put(c, freq.getOrDefault(c, 0) + 1);
    }
    
    return freq;
}
```

**Cycle Detection:**
```java
boolean detectCycle(List<Choice> last3) {
    // Check for R → P → S cycle
    return last3[0] == ROCK && 
           last3[1] == PAPER && 
           last3[2] == SCISSORS;
}
```

**Repetition Detection:**
```java
boolean detectRepetition(List<Choice> last3) {
    return last3[0] == last3[1] && last3[1] == last3[2];
}
```

**Psychological Profiling:**
```java
Choice predictAfterResult(Result lastResult) {
    if (lastResult == WIN) {
        // Players often repeat after winning
        return lastChoice;
    } else if (lastResult == LOSS) {
        // Players often switch after losing
        return getNextInCycle(lastChoice);
    }
    return randomChoice();
}
```

---

## 📊 Statistics & Scoring

### Tracked Metrics

**Basic Statistics:**
- Total Rounds: Complete game count
- Wins: Player victories
- Losses: AI victories
- Draws: Tied rounds
- Win Rate: (Wins / Total) × 100%

**Streak Tracking:**
- Current Streak: Active win/loss sequence
- Longest Win Streak: Best winning run
- Longest Loss Streak: Worst losing run

**Choice Analysis:**
- Player Choice Distribution: Frequency of R/P/S
- AI Choice Distribution: AI's selection patterns
- Most Frequent Player Choice: Your tendency

**Recent Patterns:**
- Last 20 results stored
- Used for AI prediction
- Pattern visualization

### Example Statistics Display

```
╔═══════════════════════════════════════════════════════╗
║                   GAME STATISTICS                     ║
╚═══════════════════════════════════════════════════════╝

Overall Performance:
Total Rounds: 50
Wins: 15
Losses: 28
Draws: 7
Win Rate: 30.0%

Streaks:
Current Streak: -3
Longest Win Streak: 5
Longest Loss Streak: 8

Your Choice Distribution:
✊ Rock: 18 (36.0%)
✋ Paper: 16 (32.0%)
✌ Scissors: 16 (32.0%)
```

---

## 🏗️ Code Architecture

### Class Diagram

```
┌─────────────────────────────────────────┐
│            GameEngine                   │
│  - aiPlayer: AIPlayer                   │
│  - statistics: GameStatistics           │
│  - difficulty: Difficulty               │
├─────────────────────────────────────────┤
│  + playRound(Choice): RoundResult       │
│  + setDifficulty(Difficulty)            │
│  + reset()                              │
└──────────────┬──────────────────────────┘
               │
               ├─── uses ───┐
               │             │
               ↓             ↓
┌──────────────────┐  ┌─────────────────┐
│    AIPlayer      │  │ GameStatistics  │
├──────────────────┤  ├─────────────────┤
│ - difficulty     │  │ - wins          │
│ - history        │  │ - losses        │
├──────────────────┤  │ - draws         │
│ + makeChoice()   │  │ - streaks       │
└──────────────────┘  └─────────────────┘
```

### Key Components

**Choice (Enum)**
- Represents R/P/S options
- Comparison logic
- Counter-choice calculation

**Difficulty (Enum)**
- Five difficulty levels
- Description for each

**Result (Enum)**
- WIN, LOSS, DRAW outcomes

**GameEngine (Core)**
- Orchestrates gameplay
- Manages AI and statistics
- Handles round processing

**AIPlayer (Intelligence)**
- Difficulty-based decision making
- Pattern recognition
- History tracking

**GameStatistics (Analytics)**
- Comprehensive stat tracking
- Streak calculations
- Distribution analysis

**ConsoleGame (Interface)**
- Text-based UI
- ANSI colour support
- Menu system

**GUIGame (Interface)**
- Swing-based UI
- Visual feedback
- Smooth animations

---

## 📁 Project Structure

```
rock-paper-scissors/
│
├── com/
│   └── michaelsemera/
│       └── rockpaperscissors/
│           ├── Choice.java              # Choice enumeration
│           ├── Difficulty.java          # Difficulty levels
│           ├── Result.java              # Result enumeration
│           ├── GameEngine.java          # Core game logic
│           ├── AIPlayer.java            # AI implementation
│           ├── GameStatistics.java      # Stats tracking
│           ├── RoundResult.java         # Round outcome
│           ├── ConsoleGame.java         # Console UI
│           └── GUIGame.java             # Swing GUI
│
├── README.md                            # This file
├── LICENSE                              # MIT License
└── .gitignore                           # Git ignore rules
```

---

## 🖼️ Screenshots

### Console Version

```
╔═══════════════════════════════════════════════════════╗
║                                                       ║
║          ROCK - PAPER - SCISSORS                      ║
║                                                       ║
║          The Ultimate Challenge                       ║
║                                                       ║
║          By Michael Semera                            ║
║                                                       ║
╚═══════════════════════════════════════════════════════╝

=== MAIN MENU ===
1. Quick Match
2. Best of Series
3. Change Difficulty
4. View Statistics
5. Exit

Enter your choice (1-5): 
```

### GUI Version

```
┌─────────────────────────────────────────────────────┐
│  ROCK - PAPER - SCISSORS       Difficulty: Expert  │
├─────────────────────────────────────────────────────┤
│      Wins: 5 | Losses: 12 | Draws: 3               │
│                                                     │
│    You          VS          AI                      │
│     ✊                       ✋                      │
│                                                     │
│   Paper beats Rock - AI wins!                       │
│                                                     │
├─────────────────────────────────────────────────────┤
│  [  ✊ Rock  ] [  ✋ Paper  ] [  ✌ Scissors  ]      │
│  [ New Game ] [ Statistics ] [     Exit     ]      │
└─────────────────────────────────────────────────────┘
```

---

## 🔮 Future Enhancements

### Phase 1: Gameplay
- [ ] Rock-Paper-Scissors-Lizard-Spock variant
- [ ] Multiplayer mode (local)
- [ ] Tournament brackets
- [ ] Customizable best-of lengths
- [ ] Timed matches

### Phase 2: AI Improvements
- [ ] Machine learning integration
- [ ] Neural network training
- [ ] Genetic algorithm evolution
- [ ] Ensemble AI strategies
- [ ] Difficulty auto-adjustment

### Phase 3: Features
- [ ] Sound effects
- [ ] Animated graphics
- [ ] Replay system
- [ ] Save/Load games
- [ ] Leaderboard

### Phase 4: Analysis
- [ ] Heat maps of choices
- [ ] Pattern visualization
- [ ] Strategy recommendations
- [ ] AI behaviour analysis
- [ ] Performance graphs

### Phase 5: Online
- [ ] Network multiplayer
- [ ] Global leaderboards
- [ ] Achievement system
- [ ] Profile management
- [ ] Tournament hosting

---

## 🤝 Contributing

Contributions welcome! Please follow these guidelines:

### Reporting Issues
- Check existing issues first
- Provide detailed description
- Include Java version
- Attach screenshots if relevant

### Feature Requests
- Describe feature clearly
- Explain use case
- Consider difficulty balance

### Pull Requests
1. Fork repository
2. Create feature branch
3. Follow Java conventions
4. Add JavaDoc comments
5. Test thoroughly
6. Submit PR with description

### Code Standards
- Java naming conventions (camelCase, PascalCase)
- UK English spelling (colour, behaviour, analyse)
- Comprehensive comments
- Maximum method length: 50 lines
- Meaningful variable names

---

## 📄 License

MIT License

Copyright (c) 2024 Michael Semera

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

---

## 📧 Contact

**Michael Semera**

- 💼 LinkedIn: [Michael Semera](https://www.linkedin.com/in/michael-semera-586737295/)
- 🐙 GitHub: [@MichaelKS123](https://github.com/MichaelKS123)
- 📧 Email: michaelsemera15@gmail.com

---

## 🙏 Acknowledgments

- Java Swing documentation
- Game theory research
- Pattern recognition algorithms
- AI strategy development
- Open source community

---

## 📚 References

- [Game Theory Optimal Strategies](https://en.wikipedia.org/wiki/Game_theory)
- [Pattern Recognition in Games](https://www.gamedev.net/)
- [Java Swing Tutorial](https://docs.oracle.com/javase/tutorial/uiswing/)
- [AI in Games](https://www.gamasutra.com/)

---

**Last Updated**: November 2024  
**Version**: 1.0.0  
**Status**: Complete & Production Ready

---

*Built with ♥ and competitive spirit*