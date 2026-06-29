package org.tests;

import org.base.BaseTest;
import org.pages.CreateAccountPage;
import org.pages.LoginPage;
import org.utilities.ExcelUtil;
import org.testng.annotations.Test;

public class RediffTest extends BaseTest {

    @Test
    public void createAccountTest() {

        String file = "src/main/resources/Rediff_TestData.xlsx";

        String name = ExcelUtil.getCellData(file, 1, 0);
        String username = ExcelUtil.getCellData(file, 1, 1);
        String password = ExcelUtil.getCellData(file, 1, 2);
        String day = ExcelUtil.getCellData(file, 1, 3);
        String month = ExcelUtil.getCellData(file, 1, 4);
        String year = ExcelUtil.getCellData(file, 1, 5);
        String country = ExcelUtil.getCellData(file, 1, 6);



        LoginPage login = new LoginPage(driver);
        login.clickNewUser();

        CreateAccountPage page = new CreateAccountPage(driver);

        page.createUser(name, username, password, day, month, year, country);
    }
}