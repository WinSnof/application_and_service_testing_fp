package tests.mobile;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.MainPage;
import pages.mobile.OnboardingPage;

import java.time.Duration;

public class WikipediaTests extends MobileBaseTest {

    @Test(priority = 1)
    public void testSkipOnboarding() {
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        onboardingPage.skipOnboarding();

        MainPage mainPage = new MainPage(driver);
        Assert.assertNotNull(mainPage);
    }

    @Test(priority = 2)
    public void testSearchArticle() {
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        onboardingPage.skipOnboarding();

        MainPage mainPage = new MainPage(driver);
        mainPage.startSearch("Java");

        String result = mainPage.getFirstResultText();
        Assert.assertTrue(result.contains("Java"), "Результат поиска не содержит ожидаемое слово!");
    }

    @Test(priority = 3)
    public void testEmptySearch() {
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        onboardingPage.skipOnboarding();

        MainPage mainPage = new MainPage(driver);
        mainPage.startSearch("qwertyasdfghzxcv");

        System.out.println("Тест на пустой поиск завершен");
    }

    @Test(priority = 4)
    public void testNavigationToSaved() {
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        onboardingPage.skipOnboarding();

        MainPage mainPage = new MainPage(driver);
        mainPage.openSaved();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By savedHeader = AppiumBy.xpath("//android.widget.TextView[contains(@text, 'Saved') or contains(@text, 'lists')]");

        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(savedHeader));

        Assert.assertTrue(element.isDisplayed(), "Заголовок раздела 'Saved' не найден!");
    }

}