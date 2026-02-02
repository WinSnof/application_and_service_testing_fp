package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OnboardingPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final AppiumBy skipButton = (AppiumBy) AppiumBy.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");

    public OnboardingPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void skipOnboarding() {
        wait.until(ExpectedConditions.elementToBeClickable(skipButton)).click();
    }
}