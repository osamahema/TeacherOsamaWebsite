package com.example.learningapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView pageTitle, welcomeText, lessonTitle;
    TextView lessonText, javaTitle, javaText, studentName;

    Button backButton;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        pageTitle = findViewById(R.id.pageTitle);
        welcomeText = findViewById(R.id.welcomeText);
        lessonTitle = findViewById(R.id.lessonTitle);
        lessonText = findViewById(R.id.lessonText);
        javaTitle = findViewById(R.id.javaTitle);
        javaText = findViewById(R.id.javaText);
        studentName = findViewById(R.id.studentName);
        backButton = findViewById(R.id.backButton);

        preferences = getSharedPreferences(
                "StudySettings", MODE_PRIVATE);

        loadSettings();

        backButton.setOnClickListener(v -> finish());
    }

    private void loadSettings() {

        String language = preferences.getString(
                "language", "Arabic");

        int textSize = preferences.getInt(
                "textSize", 16);

        pageTitle.setTextSize(textSize + 10);
        welcomeText.setTextSize(textSize + 2);
        lessonTitle.setTextSize(textSize + 5);
        lessonText.setTextSize(textSize);
        javaTitle.setTextSize(textSize + 5);
        javaText.setTextSize(textSize);
        studentName.setTextSize(textSize - 1);

        if (language.equals("Arabic")) {

            pageTitle.setText("مكتبة المعلم أسامة");

            welcomeText.setText(
                    "مرحباً بك في قسم المحتوى التعليمي");

            lessonTitle.setText(
                    "الدرس الأول: مقدمة في البرمجة");

            lessonText.setText(
                    "البرمجة هي عملية كتابة التعليمات والأوامر " +
                            "التي يفهمها الحاسوب لتنفيذ مهام محددة. " +
                            "وتساعدنا البرمجة على بناء التطبيقات والمواقع " +
                            "الإلكترونية وحل المشكلات.");

            javaTitle.setText("ما هي لغة Java؟");

            javaText.setText(
                    "Java هي لغة برمجة تُستخدم في تطوير العديد " +
                            "من التطبيقات والأنظمة، وتتميز بأنها لغة " +
                            "تعتمد على الكائنات.");

            studentName.setText(
                    "عمل الطالب أسامة إبراهيم وافي");

            backButton.setText(
                    "العودة إلى الصفحة الرئيسية");

            findViewById(R.id.secondMain).setLayoutDirection(
                    View.LAYOUT_DIRECTION_RTL);

        } else {

            pageTitle.setText("Teacher Osama Library");

            welcomeText.setText(
                    "Welcome to the educational content section");

            lessonTitle.setText(
                    "Lesson One: Introduction to Programming");

            lessonText.setText(
                    "Programming is the process of writing " +
                            "instructions that a computer understands " +
                            "to perform specific tasks. Programming " +
                            "helps us build applications and websites " +
                            "and solve problems.");

            javaTitle.setText("What is Java?");

            javaText.setText(
                    "Java is a programming language used to " +
                            "develop many applications and systems. " +
                            "It is an object-oriented programming language.");

            studentName.setText(
                    "Created by student Osama Ibrahim Wafi");

            backButton.setText("Back to Home Page");

            findViewById(R.id.secondMain).setLayoutDirection(
                    View.LAYOUT_DIRECTION_LTR);
        }
    }
}