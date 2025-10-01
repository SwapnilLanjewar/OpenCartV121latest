package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.LoginPage;
import utils.DriverFactory;
import utils.ExtentManager;
import utils.LoggerUtil;

public class LoginTest {
    ExtentReports report;
    ExtentTest test;

    @BeforeMethod
    public void setup() {
        DriverFactory.initDriver();
        DriverFactory.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        report = ExtentManager.getReport();
        test = report.createTest("Login Test");
        LoggerUtil.info("Browser launched and navigated to OrangeHRM");
    }

    @Test
    public void loginTest() {
        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        LoggerUtil.info("Login attempted with Admin credentials");
        test.pass("Login test executed");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
        report.flush();
        LoggerUtil.info("Browser closed");
    }
}