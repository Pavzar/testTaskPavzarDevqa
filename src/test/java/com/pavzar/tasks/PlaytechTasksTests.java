package com.pavzar.tasks;

import com.pavzar.pages.AllJobsPage;
import com.pavzar.pages.HomePage;
import com.pavzar.pages.LifeAtPlaytechPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.util.List;


public class PlaytechTasksTests extends BaseTest {

    @Test
    public void tasksUsingLocator() {
        HomePage homePage = new HomePage(driver);

        /* 1. Open a web browser at the URL https://www.playtechpeople.com; */
        homePage.visitHomePageUsingLocator();

        /* 2. Find how many locations are under the "Locations" tab and list them all. */
        List<String> locationsTabCountries = homePage.getLocations();

        Assertions.assertAll("Countries",
                () -> Assertions.assertNotNull(locationsTabCountries, "locationsTabCountries list should not be null"),
                () -> Assertions.assertFalse(locationsTabCountries.isEmpty(), "locationsTabCountries list should not be empty"),
                () -> Assertions.assertTrue(locationsTabCountries.stream().noneMatch(String::isBlank), "locationsTabCountries list should not contain blank country names")
        );

        testResults.append("Found %d locations: %s.%n"
                .formatted(locationsTabCountries.size(), String.join(", ", locationsTabCountries)));

        /* 3. In the "Who we are" section under "Life at Playtech",
            find the Casino product suite section on the page and print out the description text of the Casino unit. */
        LifeAtPlaytechPage lifeAtPlaytechPage = homePage.visitLifeAtPlaytechPageUsingLocator();
        String casinoDescription = lifeAtPlaytechPage.getCasinoDescription();

        Assertions.assertAll("Casino description",
                () -> Assertions.assertNotNull(casinoDescription, "Casino description should not be null"),
                () -> Assertions.assertFalse(casinoDescription.isBlank(), "Casino description should not be blank")
        );

        testResults.append("Casino unit description: %s%n".formatted(casinoDescription));

        /* 4. Under "All Jobs", print out a link for an available position in Estonia from both Tartu and Tallinn */
        AllJobsPage allJobsPage = lifeAtPlaytechPage.visitAllJobsPageUsingLocator();
        String tartuTallinnAvailablePositonFromEstoniaLink = allJobsPage.getTartuTallinnAvailablePositonFromEstonia();

        Assertions.assertAll("Tartu and Tallinn available position from Estonia",
                () -> Assertions.assertNotNull(tartuTallinnAvailablePositonFromEstoniaLink, "Link should not be null"),
                () -> Assertions.assertFalse(tartuTallinnAvailablePositonFromEstoniaLink.isBlank(), "Link should not be blank")
        );

        testResults.append("A link of an available position: %s".formatted(tartuTallinnAvailablePositonFromEstoniaLink));
    }

    @Test
    public void tasksUsingCoordinates() {

        testResults.append("Resolution of the screen: 1920x1080, 100% scaling.\n");

        HomePage homePage = new HomePage(driver);

        /* 1. Open a web browser at the URL https://www.playtechpeople.com; */
        homePage.visitHomePageUsingCoordinates();

        /* 2. Find how many locations are under the "Locations" tab and list them all. */
        List<String> locationsTabCountries = homePage.getLocations();

        Assertions.assertAll("Countries",
                () -> Assertions.assertNotNull(locationsTabCountries, "locationsTabCountries list should not be null"),
                () -> Assertions.assertFalse(locationsTabCountries.isEmpty(), "locationsTabCountries list should not be empty"),
                () -> Assertions.assertTrue(locationsTabCountries.stream().noneMatch(String::isBlank), "locationsTabCountries list should not contain blank country names")
        );

        testResults.append("Found %d locations: %s.%n"
                .formatted(locationsTabCountries.size(), String.join(", ", locationsTabCountries)));

        /* 3. In the "Who we are" section under "Life at Playtech",
            find the Casino product suite section on the page and print out the description text of the Casino unit. */
        LifeAtPlaytechPage lifeAtPlaytechPage = homePage.visitLifeAtPlaytechPageUsingCoordinates();
        String casinoDescription = lifeAtPlaytechPage.getCasinoDescription();

        Assertions.assertAll("Casino description",
                () -> Assertions.assertNotNull(casinoDescription, "Casino description should not be null"),
                () -> Assertions.assertFalse(casinoDescription.isBlank(), "Casino description should not be blank")
        );

        testResults.append("Casino unit description: %s%n".formatted(casinoDescription));

        /* 4. Under "All Jobs", print out a link for an available position in Estonia from both Tartu and Tallinn */
        AllJobsPage allJobsPage = lifeAtPlaytechPage.visitAllJobsPageUsingCoordinates();
        String tartuTallinnAvailablePositonFromEstoniaLink = allJobsPage.getTartuTallinnAvailablePositonFromEstonia();

        Assertions.assertAll("Tartu and Tallinn available position from Estonia",
                () -> Assertions.assertNotNull(tartuTallinnAvailablePositonFromEstoniaLink, "Link should not be null"),
                () -> Assertions.assertFalse(tartuTallinnAvailablePositonFromEstoniaLink.isBlank(), "Link should not be blank")
        );

        testResults.append("A link of an available position: %s".formatted(tartuTallinnAvailablePositonFromEstoniaLink));
    }
}
