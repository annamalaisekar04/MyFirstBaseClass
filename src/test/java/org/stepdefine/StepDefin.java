package org.stepdefine;

import java.awt.AWTException;
import java.util.List;

import org.pojo.Login;
import org.reuse.Base;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefin extends Base {
	@Given("User have to open browser")
	public void user_have_to_open_browser() throws InterruptedException {
		openChrome();
		sleep();

	}

	@When("User have to enter the url for lightinthebox login")
	public void user_have_to_enter_the_url_for_lightinthebox_login() {
		launchUrl("https://cms.thefuturewall.com/login");

	}

	@When("User have to enter the valid username and password")
	public void user_have_to_enter_the_valid_username_and_password() throws AWTException {
		Login l = new Login();
		l.getUserName().sendKeys("bala@tfw.com");
		l.getUserPass().sendKeys("Kaay*123");

	}

	@When("User have to click the login button")
	public void user_have_to_click_the_login_button() {
		Login l = new Login();
		l.getLogButton().click();

	}

	@Then("User close the browser")
	public void user_close_the_browser1() {
		driver.close();
	}

	// Scenario Outline:

	@When("User have to enter the url for TheFutureWall login")
	public void user_have_to_enter_the_url_for_TheFutureWall_login() {
		launchUrl("https://cms.thefuturewall.com/login");
	}

	@When("User have to enter the valid {string} and {string}")
	public void user_have_to_enter_the_valid_and(String emai, String pass) {
		Login l = new Login();
		l.getUserName().sendKeys(emai);
		l.getUserPass().sendKeys(pass);

	}

	// Single Dimenation
	
	@When("User have to enter the url from TheFutureWall login")
	public void user_have_to_enter_the_url_from_TheFutureWall_login() throws InterruptedException {
		openChrome();
		sleep();
		launchUrl("https://cms.thefuturewall.com/login");

	}

	@When("User have been enter the valid username and password")
	public void user_have_been_enter_the_valid_username_and_password(io.cucumber.datatable.DataTable data) {
		Login l = new Login();
		List<String> as = data.asList();
		l.getUserName().sendKeys(as.get(0));
		l.getUserPass().sendKeys(as.get(1));

	}

	@When("User have been to click the login button")
	public void user_have_been_to_click_the_login_button() {
		Login l = new Login();
		l.getLogButton().click();
	}

	@Then("User will close the browser")
	public void user_will_close_the_browser() {
		driver.close();

	}
	@Given("User have to lanuch browser")
	public void user_have_to_lanuch_browser() throws InterruptedException {
	    openChrome();
	    sleep();
	}

	@When("User have to given the url from TheFutureWall login")
	public void user_have_to_given_the_url_from_TheFutureWall_login() {
		launchUrl("https://cms.thefuturewall.com/login");
	}

	@When("User have been enter the invalid username and password")
	public void user_have_been_enter_the_invalid_username_and_password(io.cucumber.datatable.DataTable datas) {
		Login l = new Login();
		List<List<String>> list = datas.asLists();
		l.getUserName().sendKeys(list.get(0).get(1));
		l.getUserPass().sendKeys(list.get(1).get(2));
	}

	@When("User have been to click the login buttons")
	public void user_have_been_to_click_the_login_buttons() {
	    Login l = new Login();
	    l.getLogButton();
	}

	@Then("User will close the browser window")
	public void user_will_close_the_browser_window() {
	    driver.close();
	}

}
