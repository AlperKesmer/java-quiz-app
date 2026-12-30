# Java Quiz

A desktop quiz app written in Java with Swing. I made it for a university course.

## What it does

* Four topics: arrays, loops, conditional statements, and functions / methods
* Loads multiple choice questions from `questions.txt`
* Shows the score at the end and saves each result to `results.txt`

## Run it

You need a JDK.

```
javac QuizApplication.java
java QuizApplication
```

Run both commands in this folder so the app can find `questions.txt`.

## Add your own questions

Each line in `questions.txt` is one question:

```
Topic;Question;Option A;Option B;Option C;Option D;Correct letter
```
