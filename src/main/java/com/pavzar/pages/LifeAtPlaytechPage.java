package com.pavzar.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LifeAtPlaytechPage extends BasePage {

    private static final String CASINO_UNIT_XPATH = "//section[@id='component-4']" +
            "//div[contains(@class,'product-cards')]" +
            "//div[contains(@class,'product-card')][.//h4[normalize-space()='Casino']]" +
            "//p";
    private static final String ALL_JOBS_BUTTON_CSS = "a.yellow-button[href='https://www.playtechpeople.com/jobs-our/']";
    private static final String SEARCH_BLUE_BUTTON_CSS = ".jobs-filter-wrap .blue-button";

    private static final int ALL_JOBS_BUTTON_X = 1530;
    private static final int ALL_JOBS_BUTTON_Y = 40;

    public LifeAtPlaytechPage(WebDriver driver) {
        super(driver);
    }

    public String getCasinoDescription() {
        WebElement element = waitPresenceOfElement(By.xpath(CASINO_UNIT_XPATH));
        return element != null ? element.getText() : null;
    }

    public AllJobsPage visitAllJobsPageUsingLocator() {
        waitVisibilityOfElement(By.cssSelector(ALL_JOBS_BUTTON_CSS));
        clickUsingLocator(By.cssSelector(ALL_JOBS_BUTTON_CSS));
        waitForPageCompleteState();
        waitVisibilityOfElement(By.cssSelector(SEARCH_BLUE_BUTTON_CSS));
        return new AllJobsPage(driver);
    }

    public AllJobsPage visitAllJobsPageUsingCoordinates() {
        waitVisibilityOfElement(By.cssSelector(ALL_JOBS_BUTTON_CSS));
        clickUsingCoordinates(ALL_JOBS_BUTTON_X, ALL_JOBS_BUTTON_Y);
        waitForPageCompleteState();
        waitVisibilityOfElement(By.cssSelector(SEARCH_BLUE_BUTTON_CSS));
        return new AllJobsPage(driver);
    }
}
