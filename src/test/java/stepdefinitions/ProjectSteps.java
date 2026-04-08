package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;


import io.cucumber.java.en.*;

public class ProjectSteps {

    WebDriver driver;
    String selectedCity;

    // ---------- OPEN WEBSITE ----------
    @Given("user opens the Cleartrip website")
    @Given("user navigate to the website")
    public void openWebsite() {
        driver = new ChromeDriver();
        driver.get("https://www.cleartrip.com");
        driver.manage().window().maximize();
    }

    // ---------- POPUP ----------
    @And("user dismisses login popup if present")
    @And("user dismisses login pop-up")
    public void closePopup() {
        try {
            driver.findElement(By.xpath("//div[@class='pb-1 px-1 flex flex-middle nmx-1']//*[name()='svg']")).click();
        } catch (Exception e) {
        }
    }

    // ---------- ONE WAY ----------
    @And("user selects {string} option")
    public void selectOneWay(String option) {
        driver.findElement(By.id("oneway")).click();
    }

    // ---------- FROM CITY ----------
    @When("user selects a city from From suggestions")
    public void selectFromCity() {
        driver.findElement(By.xpath("//input[@placeholder='Where from?']")).click();

        selectedCity = driver.findElements(By.xpath("//ul/li")).get(0).getText();
        driver.findElements(By.xpath("//ul/li")).get(0).click();
    }

    // ---------- SAME TO CITY ----------
    @And("user selects the same city from To suggestions")
    public void selectSameCity() {
        driver.findElement(By.xpath("//input[@placeholder='Where to?']")).click();
        driver.findElements(By.xpath("//ul/li")).get(0).click();
    }

    // ---------- DIFFERENT TO CITY ----------
    @And("user selects the different city from To suggestions")
    public void selectDifferentCity() {
        driver.findElement(By.xpath("//input[@placeholder='Where to?']")).click();
        driver.findElements(By.xpath("//ul/li")).get(1).click();
    }

    // ---------- ONLY TO CITY ----------
    @When("user selects a city from To suggestions")
    public void selectOnlyToCity() {
        driver.findElement(By.xpath("//input[@placeholder='Where to?']")).click();
        driver.findElements(By.xpath("//ul/li")).get(0).click();
    }

    // ---------- DATE ----------
    @And("user selects a future departure date")
    public void selectDate() {
        driver.findElement(By.xpath("//div[@class='sc-aXZVg dSvAMK mr-2 mt-1']//*[name()='svg']")).click();
        driver.findElement(By.xpath("//div[@aria-label='Sat Apr 11 2026']//div[contains(@class,'day-gridContent')]")).click();
    }

    // ---------- SEARCH ----------
    @And("user clicks on Search Flights")
    public void clickSearch() {
        driver.findElement(By.xpath("//button[.//h4[contains(text(),'Search')]]")).click();
    }

    // ---------- ERROR VALIDATION ----------
    @Then("error message should be displayed")
    public void verifyError() {

        try {
            // Try all your error locators
            String errorMessage = "";

            try {
                errorMessage = driver.findElement(By.xpath("//span[@class='fw-500 fs-2 ml-4']")).getText();
            } catch (Exception e1) {
                try {
                    errorMessage = driver.findElement(By.xpath("//span[text()='Enter departure airport / city']")).getText();
                } catch (Exception e2) {
                    errorMessage = driver.findElement(By.xpath("//span[contains(text(),'Enter arrival airport')]")).getText();
                }
            }

            System.out.println("Error Message: " + errorMessage);

            Assert.assertTrue(errorMessage.length() > 0);

        } catch (Exception e) {
            throw new RuntimeException("FAIL: Error message not found");
        }
    }
}