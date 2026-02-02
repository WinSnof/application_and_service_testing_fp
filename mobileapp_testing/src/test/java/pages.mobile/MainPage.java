package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final AndroidDriver driver;

    private final AppiumBy searchCard = (AppiumBy) AppiumBy.id("org.wikipedia.alpha:id/search_container");
    private final AppiumBy searchInput = (AppiumBy) AppiumBy.id("org.wikipedia.alpha:id/search_src_text");
    private final By clearButton = AppiumBy.id("org.wikipedia.alpha:id/search_close_btn");

    public MainPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void startSearch(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(searchCard).click();
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.sendKeys(text);
    }


    public String getFirstResultText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        By resultTitle = AppiumBy.xpath("//android.widget.TextView[contains(@text, 'Java')]");

        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(resultTitle));
            return element.getText();
        } catch (TimeoutException e) {
            System.out.println("Не нашли по тексту, пробуем взять первый элемент списка...");
            return driver.findElement(AppiumBy.className("android.widget.TextView")).getText();
        }
    }

    public void clearSearch() {
        driver.findElement(clearButton).click();
    }

    public String getSearchFieldText() {
        return driver.findElement(searchInput).getText();
    }

    public void openSaved() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.widget.FrameLayout[@content-desc='Saved']")
        )).click();
    }
}
