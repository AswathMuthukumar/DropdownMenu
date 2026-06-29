package org.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class CreateAccountPage {

    WebDriver driver;

    public CreateAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[contains(@name,'name')]")
    WebElement name;

    @FindBy(xpath = "//input[contains(@name,'login')]")
    WebElement username;

    @FindBy(xpath = "//input[@value='Check availability']")
    WebElement checkBtn;

    @FindBy(id = "radio_login")
    WebElement suggestion;

    @FindBy(id = "newpasswd")
    WebElement password;

    @FindBy(id = "newpasswd1")
    WebElement confirmPassword;

    @FindBy(xpath = "//select[contains(@name,'DOB_Day')]")
    WebElement day;

    @FindBy(xpath = "//select[contains(@name,'DOB_Month')]")
    WebElement month;

    @FindBy(xpath = "//select[contains(@name,'DOB_Year')]")
    WebElement year;

    @FindBy(xpath = "//select[contains(@name,'country')]")
    WebElement country;

    public void createUser(String n, String u, String p,
                           String d, String m, String y, String expectedCountry) {

        name.sendKeys(n);
        username.sendKeys(u);

        checkBtn.click();
        suggestion.click();

        password.sendKeys(p);
        confirmPassword.sendKeys(p);

        new Select(day).selectByVisibleText(d);
        new Select(month).selectByVisibleText(m);
        new Select(year).selectByVisibleText(y);

        handleCountry(expectedCountry);

    }

    public void handleCountry(String expectedCountry) {

        Select countrySelect = new Select(country);

        List<WebElement> countries = countrySelect.getOptions();

        for (WebElement option : countries) {
            System.out.println(option.getText());
        }

        System.out.println("Total Size of the Given Countries is " + countries.size());

        countrySelect.selectByVisibleText(expectedCountry);

        String selectedCountry = countrySelect.getFirstSelectedOption().getText();
        System.out.println(selectedCountry);

        String actualCountry = selectedCountry;

        if (actualCountry.equals(expectedCountry)) {
            System.out.println("Validate successfully");
        } else {
            System.out.println("not validated");
        }

        Assert.assertEquals(actualCountry, expectedCountry, "Country validation FAILED!");
    }
}
