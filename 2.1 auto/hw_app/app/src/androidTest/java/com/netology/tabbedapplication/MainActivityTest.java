package com.netology.tabbedapplication;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.swipeLeft;
import static androidx.test.espresso.action.ViewActions.swipeRight;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Test;
import org.junit.runner.RunWith;

@LargeTest
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Test
    public void mainActivityTest() {
        try (ActivityScenario<MainActivity> scenario =
                     ActivityScenario.launch(MainActivity.class)) {

            onView(withText("Page: 1")).check(matches(isDisplayed()));

            onView(withId(R.id.view_pager)).perform(swipeLeft());
            onView(withText("Page: 2")).check(matches(isDisplayed()));

            onView(withId(R.id.view_pager)).perform(swipeRight());
            onView(withText("Page: 1")).check(matches(isDisplayed()));
        }
    }
}
