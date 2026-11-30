package com.example.learningapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup languageGroup, sizeGroup;

    TextView appTitle, welcomeText;
    TextView settingsTitle, languageLabel, sizeLabel;
    TextView tipText, statusText, studentName;

    Button saveButton, openPageButton;

    SharedPreferences preferences;

    String currentLanguage;
    int currentTextSize;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        languageGroup = findViewById(R.id.languageGroup);
        sizeGroup = findViewById(R.id.sizeGroup);

        appTitle = findViewById(R.id.appTitle);
        welcomeText = findViewById(R.id.welcomeText);

        settingsTitle = findViewById(R.id.settingsTitle);
        languageLabel = findViewById(R.id.languageLabel);
        sizeLabel = findViewById(R.id.sizeLabel);

        tipText = findViewById(R.id.tipText);
        statusText = findViewById(R.id.statusText);
        studentName = findViewById(R.id.studentName);

        saveButton = findViewById(R.id.saveButton);
        openPageButton = findViewById(R.id.openPageButton);

        preferences = getSharedPreferences(
                "StudySettings", MODE_PRIVATE);

        loadPreferences();

        saveButton.setOnClickListener(v -> savePreferences());

        openPageButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    SecondActivity.class);
            startActivity(intent);
        });
    }

    private void savePreferences() {

        String language = "English";
        int textSize = 16;

        if (languageGroup.getCheckedRadioButtonId()
                == R.id.arabicOption) {
            language = "Arabic";
        }

        int selectedSize = sizeGroup.getCheckedRadioButtonId();

        if (selectedSize == R.id.smallOption) {
            textSize = 14;
        } else if (selectedSize == R.id.largeOption) {
            textSize = 22;
        }

        preferences.edit()
                .putString("language", language)
                .putInt("textSize", textSize)
                .apply();

        currentLanguage = language;
        currentTextSize = textSize;

        updateInterface();

        if (currentLanguage.equals("Arabic")) {
            statusText.setText("تم حفظ الإعدادات بنجاح");
        } else {
            statusText.setText("Preferences saved successfully!");
        }
    }

    private void loadPreferences() {

        currentLanguage = preferences.getString(
                "language", "Arabic");

        currentTextSize = preferences.getInt(
                "textSize", 16);

        if (currentLanguage.equals("Arabic")) {
            languageGroup.check(R.id.arabicOption);
        } else {
            languageGroup.check(R.id.englishOption);
        }

        if (currentTextSize == 14) {
            sizeGroup.check(R.id.smallOption);
        } else if (currentTextSize == 22) {
            sizeGroup.check(R.id.largeOption);
        } else {
            currentTextSize = 16;
            sizeGroup.check(R.id.mediumOption);
        }

        updateInterface();
    }

    private void updateInterface() {

        appTitle.setTextSize(currentTextSize + 12);
        welcomeText.setTextSize(currentTextSize + 3);
        settingsTitle.setTextSize(currentTextSize + 4);
        languageLabel.setTextSize(currentTextSize + 1);
        sizeLabel.setTextSize(currentTextSize + 1);
        tipText.setTextSize(currentTextSize);
        studentName.setTextSize(currentTextSize - 1);

        if (currentLanguage.equals("Arabic")) {

            appTitle.setText("المعلم أسامة");

            welcomeText.setText(
                    "مرحبا بكم في تطبيق المعلم اسامة للعديد من الكورسات");

            settingsTitle.setText("إعدادات التعلم");
            languageLabel.setText("لغة التطبيق");
            sizeLabel.setText("حجم النص");

            ((RadioButton) findViewById(R.id.englishOption))
                    .setText("إنجليزي");

            ((RadioButton) findViewById(R.id.arabicOption))
                    .setText("عربي");

            ((RadioButton) findViewById(R.id.smallOption))
                    .setText("صغير");

            ((RadioButton) findViewById(R.id.mediumOption))
                    .setText("وسط");

            ((RadioButton) findViewById(R.id.largeOption))
                    .setText("كبير");

            tipText.setText(
                    "نصيحة مبرمج: اذا كودك البرمجي اشتغل لا تلعب فيه");

            saveButton.setText("حفظ الإعدادات");
            openPageButton.setText("المحتوى التعليمي");

            studentName.setText("عمل الطالب أسامة إبراهيم وافي");

            findViewById(R.id.main).setLayoutDirection(
                    View.LAYOUT_DIRECTION_RTL);

        } else {

            appTitle.setText("Teacher Osama");

            welcomeText.setText(
                    "Welcome to Teacher Osama application for many courses");

            settingsTitle.setText("Learning Preferences");
            languageLabel.setText("Application Language");
            sizeLabel.setText("Text Size");

            ((RadioButton) findViewById(R.id.englishOption))
                    .setText("English");

            ((RadioButton) findViewById(R.id.arabicOption))
                    .setText("Arabic");

            ((RadioButton) findViewById(R.id.smallOption))
                    .setText("Small");

            ((RadioButton) findViewById(R.id.mediumOption))
                    .setText("Medium");

            ((RadioButton) findViewById(R.id.largeOption))
                    .setText("Large");

            tipText.setText(
                    "Programmer Tip: If your code works, don't mess with it.");

            saveButton.setText("Save Preferences");
            openPageButton.setText("Educational Content");

            studentName.setText(
                    "Created by student Osama Ibrahim Wafi");

            findViewById(R.id.main).setLayoutDirection(
                    View.LAYOUT_DIRECTION_LTR);
        }
    }
}