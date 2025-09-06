package stepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefination {
	WebDriver driver;
	String Expected_Emp="";
	String Actual_Emp="";
	@Given("i want to luanch url {string} ina browser")
	public void i_want_to_luanch_url_ina_browser(String url) {
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	}

	@When("i enter usernsme as {string} and enter password as {string}")
	public void i_enter_usernsme_as_and_enter_password_as(String user, String pass) {
		driver.findElement(By.name("txtUsername")).sendKeys(user);
		driver.findElement(By.name("txtPassword")).sendKeys(pass);
	   
	}

	@When("i click login buttion")
	public void i_click_login_buttion() {
	   driver.findElement(By.id("btnLogin")).click();
	}

	@Then("i validate url")
	public void i_validate_url() {
	  String Expected = "dashboard";
	  String Actual = driver.getCurrentUrl();
	  if (Actual.contains(Expected))
	  {
		  System.out.println("Adminlogin Success     "+Expected+"         "+Actual);
	  }
	  else
	  {
		  
		  System.out.println("Login Unsuccess    "+Expected+"     "+Actual);
	  }
	}

	@When("i close browser")
	public void i_close_browser() {
	    driver.close();
	}
	@When("navigate to add employee page")
	public void navigate_to_add_employee_page() {
	   driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
	   driver.findElement(By.xpath("//a[@id='menu_pim_addEmployee']")).click();
	}

	@When("i enter first name as {string}")
	public void i_enter_first_name_as(String FirstName) {
	    driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys(FirstName);
	}

	@When("i enter middle name as {string}")
	public void i_enter_middle_name_as(String MiddleName) {
	    driver.findElement(By.xpath("//input[@id='middleName']")).sendKeys(MiddleName);
	}

	@When("i enter last name as {string}")
	public void i_enter_last_name_as(String LastName) {
		 driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys(LastName);
	}

	@When("i capture emp id value")
	public void i_capture_emp_id_value() {
	   Expected_Emp= driver.findElement(By.id("employeeId")).getAttribute("value");
	}

	@When("i click save button")
	public void i_click_save_button() {
	    driver.findElement(By.xpath("//input[@id='btnSave']")).click();
	}

	@When("i captured Employee id value")
	public void i_captured_Employee_id_value() {
	   Actual_Emp = driver.findElement(By.xpath("//input[@id='personal_txtEmployeeId']")).getAttribute("value");
	   if (Actual_Emp.equals(Expected_Emp))
	   {
		Reporter.log("Employee added sucess "+Expected_Emp+"         "+ Actual_Emp,true);
	}
	   else
	   {
		   Reporter.log("Employee added Unsuccess "+Expected_Emp+"         "+ Actual_Emp,true);
	   }
	}


}
