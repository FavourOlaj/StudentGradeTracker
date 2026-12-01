# Student Grade Tracker

COSC 112 Computer Science I final project, Bowie State University, Fall 2026.
Author: Adewale Olajuyin

A Java console program for keeping track of students and their grades.

## Features
- Add, view and remove students (each one has a unique ID)
- Add grades from 0 to 100, with input checking
- Each student's average, highest and lowest grade, and letter grade
- Class report with the class average, the top student and how many of each letter grade
- Save students to `grades.txt` and load them back

## Files
- `Student.java`: one student's ID, name and grades, plus the grade math
- `GradeTracker.java`: the list of students, searching, the class stats and file saving and loading
- `Main.java`: the menu and user input

## How to run
```
javac *.java
java Main
```
