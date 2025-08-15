# Java Console Quiz App (File-based with Timer)

## 📌 Project Overview
This is a **console-based quiz application** written in Java.  
It reads questions from a **text file (`questions.txt`)**, gives the player a **time limit per question**, and calculates the final score.

### ✨ Features
- Reads questions from a file — easy to update without changing Java code.
- 10-second timer for each question.
- Immediate feedback after each answer.
- Score summary with performance message.
- Supports unlimited questions.
- Simple text-based format for questions.

---

## 📂 File Structure

Question.java  # java file
QuizAppWithTimer.java # Main Java program
questions.txt # Question bank
README.md # Project documentation

## 📝 Question File Format
The `questions.txt` file must follow this format:

Question text here
A) Option 1
B) Option 2
C) Option 3
D) Option 4
B

- Each question block contains:
  1. **Question text** (1 line)
  2. **4 options** (each on a new line)
  3. **Correct answer letter** (`A`, `B`, `C`, or `D`)
  4. **Blank line** (separates questions)

Example:
Which programming language is platform-independent?
A) C
B) Java
C) Assembly
D) Pascal
B

---

## ⚙️ How to Run

1. **Save your questions** in `questions.txt` using the correct format.

2. **Compile** the Java file:
   
javac QuizAppWithTimer.java

3. Run the program:

java QuizAppWithTimer

⏳ Timer Behavior
You have 10 seconds to answer each question.

If time runs out:

Your answer will be skipped.

The correct answer will be displayed.

If you answer in time, it checks correctness immediately.

📌 Example Output

=== Welcome to the Java Quiz ===
You have 10 seconds for each question.
Enter your answer as A, B, C, or D

1. Which programming language is platform-independent?
A) C
B) Java
C) Assembly
D) Pascal
Your answer: B
✅ Correct!

=== Quiz Completed ===
Your Score: 8/10
👍 Good job! You passed.

📚 Skills Demonstrated

File I/O in Java (BufferedReader, FileReader)
Object-Oriented Programming (classes & objects)
Collections API (List, ArrayList)
Control flow & logic
Timer and scheduling (java.util.Timer, TimerTask)

💡 Future Improvements

Save scores to a scoreboard file.
Randomize question order.
Allow multiple players in one session.
Add difficulty levels.

👨‍💻 Author
Hemanth K R




