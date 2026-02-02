package com.pavzar.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public abstract class BasePage {
    protected WebDriver driver;
    private final WebDriverWait wait;

    private static final String DECLINE_COOKIES_BUTTON_ID = "CybotCookiebotDialogBodyButtonDecline";
    private static final int COOKIES_X = 670;
    private static final int COOKIES_Y = 700;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void visit(String url) {
        driver.get(url);
    }

    protected WebElement waitVisibilityOfElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitPresenceOfElement(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected List<WebElement> waitPresenceOfElements(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    protected void waitForPageCompleteState() {
        wait.until(driver -> "complete".equals(((JavascriptExecutor) driver)
                .executeScript("return document.readyState")));
    }

    protected void clickUsingCoordinates(int x, int y) {
        PointerInput mouse = new PointerInput(PointerInput.Kind.MOUSE, "default mouse");

        Sequence click = new Sequence(mouse, 1)
                .addAction(mouse.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(mouse.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(mouse.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        ((RemoteWebDriver) driver).perform(Collections.singletonList(click));
    }

    protected void denyCookiesUsingCoordinates() {
        waitVisibilityOfElement(By.id(DECLINE_COOKIES_BUTTON_ID));
        clickUsingCoordinates(COOKIES_X, COOKIES_Y);
    }

    protected void clickUsingLocator(By locator) {
        WebElement element = waitVisibilityOfElement(locator);
        element.click();
    }

    protected void denyCookiesUsingLocator() {
        clickUsingLocator(By.id(DECLINE_COOKIES_BUTTON_ID));
    }
}
