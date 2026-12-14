package com.example.espressoappformentoring;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class ToolbarTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testToolbarMenuDismissal() {
        // Шаг 1: Открываем меню "три точки" (Overflow menu)
        openActionBarOverflowOrOptionsMenu(
                InstrumentationRegistry.getInstrumentation().getTargetContext()
        );

        // Шаг 2: Проверяем, что пункт "Settings" отображается.
        // ВАЖНО: Если в вашем res/values/strings.xml пункт называется "Настройки",
        // замените "Settings" на "Настройки" в двух местах ниже.
        onView(withText("Settings")).check(matches(isDisplayed()));

        // Шаг 3: Закрываем меню нажатием системной кнопки "Назад" (самый надежный способ в Espresso)
        pressBack();

        // Шаг 4: Проверяем, что меню исчезло
        onView(withText("Settings")).check(doesNotExist());
    }
}