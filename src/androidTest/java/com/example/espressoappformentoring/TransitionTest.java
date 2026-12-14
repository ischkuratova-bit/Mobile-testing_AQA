package com.example.espressoappformentoring;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

@RunWith(AndroidJUnit4.class)
public class TransitionTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testFragmentTransitions() {
        // 1. Проверяем, что мы на FirstFragment
        onView(withId(R.id.button_first)).check(matches(isDisplayed()));

        // 2. Переходим на SecondFragment
        onView(withId(R.id.button_first)).perform(click());

        // 3. Проверяем, что перешли на второй фрагмент (проверяем наличие кнопки возврата)
        onView(withId(R.id.button_second)).check(matches(isDisplayed()));

        // 4. Возвращаемся назад с помощью системной кнопки "Назад"
        pressBack();

        // 5. Проверяем, что вернулись на первый экран
        onView(withId(R.id.button_first)).check(matches(isDisplayed()));
    }
}

