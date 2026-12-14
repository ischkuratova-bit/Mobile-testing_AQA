package com.example.espressoappformentoring;


import android.content.pm.ActivityInfo;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testTextInputAndOrientationChange() {
        String testText = "Привет, Espresso!";

        // 1. Вводим текст в поле ввода (edit_text)
        onView(withId(R.id.edit_text)).perform(replaceText(testText));

        // 2. Проверяем, что текст успешно отобразился в поле ввода
        onView(withId(R.id.edit_text)).check(matches(withText(testText)));

        // 3. Изменяем ориентацию экрана на альбомную (Landscape)
        activityScenarioRule.getScenario().onActivity(activity ->
                activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE)
        );

        // 4. ИСПРАВЛЕНО: Проверяем, что текст исчез из отображаемой текстовой метки (text_view)
        onView(withId(R.id.text_view)).check(matches(withText("")));

        // 5. Возвращаем портретную ориентацию эмулятора (Portrait)
        activityScenarioRule.getScenario().onActivity(activity ->
                activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT)
        );
    }
}