package com.example.espressoappformentoring;


import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class ToastTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testFabSnackbarMessage() {
        // Текст сообщения из MainActivity.kt
        final String expectedText = "May be some teast text";

        // 1. Кликаем по кнопке с письмом в тестовом потоке
        onView(withId(R.id.fab)).perform(click());

        // 2. ИСПРАВЛЕНО: Прямая проверка Snackbar (удален конфликтующий inRoot)
        onView(withText(expectedText)).check(matches(isDisplayed()));
    }
}