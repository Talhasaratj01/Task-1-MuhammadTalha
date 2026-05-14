# Number Guessing Game (Java)

A simple command-line number guessing game with robust input validation and per-round scoring.

Features
- Guess a number between 1 and 100.
- Up to 10 attempts per round.
- Input validation: accepts only a single integer per line and re-prompts on invalid input.
- Tracks rounds won (session score).
- Clear feedback: "Too High" / "Too Low" and remaining attempts.

Files
- `DecodeLabs_Java_P1.java` — main program (located in this folder).

Build & Run

From the `Number _Game` folder:
```powershell
cd D:\Decodelabs\DecodeLabs_Java_P1.java\Number _Game
javac DecodeLabs_Java_P1.java
java DecodeLabs_Java_P1
```

Notes
- Enter only an integer when prompted for a guess; invalid input is handled gracefully.
- After each round you can choose to play again by typing `Y` or `N`.

Example session
```
Welcome to the Number Guessing Game!
Guess a number between 1 and 100.
You have up to 10 attempts per round.

Attempt 1/10:
50
Too Low! Try again.
Remaining attempts: 9

... 

Correct! You guessed it!
Play Again? (Y/N): N

Session over!
Final score (rounds won): 1
```

Would you like a root `README.md` linking all projects in this workspace or a single repo that contains the `ATM`, `gradecalculator`, and `Number _Game` folders? If yes, tell me the preferred repo name and visibility and I can initialize and push it to GitHub for you.
