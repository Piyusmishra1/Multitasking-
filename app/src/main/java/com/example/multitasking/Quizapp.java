package com.example.multitasking;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Quizapp extends AppCompatActivity {

    TextView questionText, scoreText;
    Button option1, option2, option3, option4, nextButton, backButton;
    int currentIndex = 0;
    int score = 0;
    List<Question> questions;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quizapp);

        questionText = findViewById(R.id.questionText);
        scoreText = findViewById(R.id.scoreText);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextButton = findViewById(R.id.nextButton);
        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Quizapp.this,Allfunctionpage.class);
                startActivity(i);
                finish();
            }
        });

        questions = Question.getShuffledQuestions();
        showQuestion();

        View.OnClickListener optionClick = v -> {
            Button selected = (Button) v;
            checkAnswer(selected.getText().toString());
        };

        option1.setOnClickListener(optionClick);
        option2.setOnClickListener(optionClick);
        option3.setOnClickListener(optionClick);
        option4.setOnClickListener(optionClick);

        nextButton.setOnClickListener(v -> {
            currentIndex++;
            if (currentIndex < questions.size()) {
                showQuestion();
            } else {
                Toast.makeText(this, "Final Score: " + score + "/10 🎯", Toast.LENGTH_LONG).show();
                resetQuiz();
            }
        });

        backButton.setOnClickListener(v -> finish());
    }


    void showQuestion() {
        Question q = questions.get(currentIndex);
        questionText.setText(q.question);
        option1.setText(q.option1);
        option2.setText(q.option2);
        option3.setText(q.option3);
        option4.setText(q.option4);
        animateQuestion();
        updateScore();
    }

    void checkAnswer(String selectedOption) {
        Question q = questions.get(currentIndex);
        if (selectedOption.equals(q.correctAnswer)) {
            score++;
            Toast.makeText(this, "Correct 🎉", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Wrong ❌", Toast.LENGTH_SHORT).show();
        }
        updateScore();
    }

    void updateScore() {
        scoreText.setText("Score: " + score);
    }

    void resetQuiz() {
        score = 0;
        currentIndex = 0;
        questions = Question.getShuffledQuestions();
        showQuestion();
    }

    void animateQuestion() {
        AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
        anim.setDuration(500);
        questionText.startAnimation(anim);
    }

    static class Question {
        String question, option1, option2, option3, option4, correctAnswer;

        Question(String q, String a, String b, String c, String d, String correct) {
            question = q;
            option1 = a;
            option2 = b;
            option3 = c;
            option4 = d;
            correctAnswer = correct;
        }

        static List<Question> getShuffledQuestions() {
            List<Question> list = new ArrayList<>();
            list.add(new Question("Capital of France?", "Berlin", "London", "Paris", "Madrid", "Paris"));
            list.add(new Question("Red planet is?", "Earth", "Mars", "Venus", "Jupiter", "Mars"));
            list.add(new Question("Author of 'Romeo and Juliet'?", "Shakespeare", "Milton", "Hemingway", "Tolstoy", "Shakespeare"));
            list.add(new Question("Which number is even?", "3", "5", "8", "9", "8"));
            list.add(new Question("2 + 2 = ?", "3", "4", "5", "6", "4"));
            list.add(new Question("Sun rises in the...?", "East", "West", "North", "South", "East"));
            list.add(new Question("Fastest land animal?", "Tiger", "Horse", "Cheetah", "Elephant", "Cheetah"));
            list.add(new Question("Which is a fruit?", "Carrot", "Potato", "Apple", "Spinach", "Apple"));
            list.add(new Question("Water freezes at?", "0°C", "100°C", "50°C", "20°C", "0°C"));
            list.add(new Question("Color of sky?", "Green", "Blue", "Red", "Black", "Blue"));
            Collections.shuffle(list);
            return list;
        }
    }
}
