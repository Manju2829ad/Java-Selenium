package com.project.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.project.genericutils.BaseTest;

import dataproviders.LoginDataProvider;
import pages.LoginPage;

public class LoginTest extends BaseTest {

	@Test (enabled=false, dataProvider = "loginData",
		      dataProviderClass = LoginDataProvider.class)
		public void loginTest(String tcId,
		                      String username,
		                      String password,
		                      String expected) {

		    System.out.println("Executing: " + tcId);

		    LoginPage loginPage = new LoginPage();
		    loginPage.login(username, password);

		    if (expected.equalsIgnoreCase("SUCCESS")) {
		        Assert.assertFalse(loginPage.isErrorDisplayed());
		    } else {
		        Assert.assertTrue(loginPage.isErrorDisplayed());
		    }
		}
}