package com.pavzar.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class HomePage extends BasePage {

    private static final String PLAYTECHPEOPLE_HOME_PAGE_URL = "https://www.playtechpeople.com";

    private static final String LOCATIONS_TAB_COUNTRIES_CSS = ".location-wrap__item--bottom .item-title";
    private static final String LIFE_AT_PLAYTECH_TAB_ID = "menu-item-49";
    private static final String WHO_WE_ARE_ID = "menu-item-47";
    private static final String ABOUT_US_TEXT_CSS = "p.banner-uppertitle";

    private static final int LIFE_AT_PLAYTECH_X = 850;
    private static final int LIFE_AT_PLAYTECH_Y = 40;
    private static final int WHO_WE_ARE_X = 850;
    private static final int WHO_WE_ARE_Y = 125;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void visitHomePageUsingLocator() {
        visit(PLAYTECHPEOPLE_HOME_PAGE_URL);
        denyCookiesUsingLocator();
    }

    public List<String> getLocations() {
        return waitPresenceOfElements(By.cssSelector(LOCATIONS_TAB_COUNTRIES_CSS)).stream()
                .map(element -> element.getDomProperty("textContent"))
                .map(textContent -> textContent == null ? "" : textContent.strip())
                .toList();
    }

    public LifeAtPlaytechPage visitLifeAtPlaytechPageUsingLocator() {
        waitVisibilityOfElement(By.id(LIFE_AT_PLAYTECH_TAB_ID));
        clickUsingLocator(By.id(LIFE_AT_PLAYTECH_TAB_ID));
        waitVisibilityOfElement(By.id(WHO_WE_ARE_ID));
        clickUsingLocator(By.id(WHO_WE_ARE_ID));
        waitForPageCompleteState();
        waitVisibilityOfElement(By.cssSelector(ABOUT_US_TEXT_CSS));

        return new LifeAtPlaytechPage(driver);
    }

    public LifeAtPlaytechPage visitLifeAtPlaytechPageUsingCoordinates() {
        waitVisibilityOfElement(By.id(LIFE_AT_PLAYTECH_TAB_ID));
        clickUsingCoordinates(LIFE_AT_PLAYTECH_X, LIFE_AT_PLAYTECH_Y);
        waitVisibilityOfElement(By.id(WHO_WE_ARE_ID));
        clickUsingCoordinates(WHO_WE_ARE_X, WHO_WE_ARE_Y);
        waitForPageCompleteState();
        waitVisibilityOfElement(By.cssSelector(ABOUT_US_TEXT_CSS));

        return new LifeAtPlaytechPage(driver);
    }

    public void visitHomePageUsingCoordinates() {
        visit(PLAYTECHPEOPLE_HOME_PAGE_URL);
        denyCookiesUsingCoordinates();
    }
}
