package Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.AdminPage;
import org.testng.Assert;

public class AdminTest extends BaseTest {

	@Test(priority=1)
	public void Verify_Admin_button() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);

		ap.Click_Admin_btn();
		Thread.sleep(1000);

		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()=\"Admin\"]")));

		String page = driver.getPageSource();
		Assert.assertTrue(page.contains("Admin"), "The page does not contains Admin.");
	}

	@Test(priority=2)
	public void Verify_HeaderOptions_Visible_and_Clickable() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);

		WebElement user_management = driver.findElement(By.xpath("//span[text()=\"User Management \"]"));
		Assert.assertTrue(user_management.isDisplayed(), "");	
		WebDriverWait user_ManagementWait = new WebDriverWait(driver,Duration.ofSeconds(5));
		user_ManagementWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"User Management \"]")));


		WebElement job = driver.findElement(By.xpath("//span[text()=\"Job \"]"));
		Assert.assertTrue(job.isDisplayed(), "The Job option is not displayed.");	
		WebDriverWait job_wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		job_wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"Job \"]")));


		WebElement organization = driver.findElement(By.xpath("//span[text()=\"Organization \"]"));
		Assert.assertTrue(organization.isDisplayed(), "The organization option is not displayed.");	
		WebDriverWait organizationWait = new WebDriverWait(driver,Duration.ofSeconds(5));
		organizationWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"Organization \"]")));


		WebElement Qualification = driver.findElement(By.xpath("//span[text()=\"Qualifications \"]"));
		Assert.assertTrue(Qualification.isDisplayed(), "The Qualification option is not displayed.");	
		WebDriverWait QualificationWait  = new WebDriverWait(driver,Duration.ofSeconds(5));
		QualificationWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()=\"Qualifications \"]")));



		ap.Click_More_btn();
		Thread.sleep(1000);


		WebDriverWait NationalitiesWait = new WebDriverWait(driver,Duration.ofSeconds(10));
		NationalitiesWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Nationalities']")));
		WebElement nationalities = driver.findElement(By.xpath("//a[normalize-space()='Nationalities']"));
		Assert.assertTrue(nationalities.isDisplayed(), "The nationalities option is not displayed.");




		WebElement Corporate_Branding = driver.findElement(By.xpath("//a[normalize-space()='Corporate Branding']"));
		Assert.assertTrue(Corporate_Branding.isDisplayed(), "The Corporate Branding option is not displayed.");
		WebDriverWait corporate_branding_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		corporate_branding_wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Corporate Branding']")));



		WebElement Configuration = driver.findElement(By.xpath("//span[normalize-space()='Configuration']"));
		Assert.assertTrue(Configuration.isDisplayed(), "The Configuration option is not displayed.");
		WebDriverWait configuration_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		configuration_wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Configuration']")));



		WebElement help = driver.findElement(By.xpath("(//button[@class=\"oxd-icon-button\"])[1]"));
		Assert.assertTrue(help.isDisplayed(), "The help icon is not displaying");
		WebDriverWait help_wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		help_wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@class=\"oxd-icon-button\"])[1]")));		



	}

	@Test(priority=3)
	public void Verify_System_Users() {

		WebElement system_users = driver.findElement(By.xpath("//h5[text()=\"System Users\"]"));
		Assert.assertTrue(system_users.isDisplayed(), "The System Users is not displaying.");

	}

	@Test(priority=4)
	public void Verify_DropDown_Btn_System_Users() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement dropdown = driver.findElement(By.xpath("(//button[@class=\"oxd-icon-button\"])[1]"));
		Assert.assertTrue(dropdown.isDisplayed());
		ap.Click_Dropdown_btn_in_systemUsers();
		Thread.sleep(1000);
		dropdown.click();

	}

	@Test(priority=5)
	public void Verify_Options_in_SystemUsers() {

		//Username
		WebElement username = driver.findElement(By.xpath("//label[text()=\"Username\"]"));
		Assert.assertTrue(username.isDisplayed(), "The username option is not displayed.");
		WebDriverWait user_name = new WebDriverWait(driver,Duration.ofSeconds(5));
		user_name.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Username\"]")));	

		//User Role
		WebElement User_Role = driver.findElement(By.xpath("//label[text()=\"User Role\"]"));
		Assert.assertTrue(User_Role.isDisplayed(), "The User Role option is not displayed");
		WebDriverWait user_role = new WebDriverWait(driver,Duration.ofSeconds(5));
		user_role.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"User Role\"]")));	

		//Employee Name
		WebElement employee_name = driver.findElement(By.xpath("//label[text()=\"Employee Name\"]"));
		Assert.assertTrue(employee_name.isDisplayed(), "The Employee  option is dot displayed");
		WebDriverWait emp_name = new WebDriverWait(driver,Duration.ofSeconds(5));
		emp_name.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Employee Name\"]")));	

		//Status
		WebElement status = driver.findElement(By.xpath("//label[text()=\"Status\"]"));
		Assert.assertTrue(status.isDisplayed(), "The Status option is not displayed;");
		WebDriverWait sts = new WebDriverWait(driver,Duration.ofSeconds(5));
		sts.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Status\"]")));	

	}

	@Test(priority=6)
	public void Verify_Reset_btn() throws InterruptedException {
		WebElement reset_btn = driver.findElement(By.xpath("//button[text()=\" Reset \"]"));
		Assert.assertTrue(reset_btn.isDisplayed(), "The Reset button is not displayed.");
		reset_btn.click();
		Thread.sleep(1000);
	}

	@Test(priority=7)
	public void Verify_Search_btn() throws InterruptedException {
		WebElement search_btn = driver.findElement(By.xpath("//button[text()=\" Search \"]"));
		Assert.assertTrue(search_btn.isDisplayed(), "The Reset button is not displayed.");
		search_btn.click();
		Thread.sleep(1000);
	}

	@Test(priority=8)
	public void Verify_Add_btn_is_visible() {
		WebElement add_btn = driver.findElement(By.xpath("//button[text()=\" Add \"]"));
		Assert.assertTrue(add_btn.isDisplayed(), "The Add button is not displayed.");

	}


	@Test(priority=9)
	public void Verify_Add_button() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);

		ap.Click_Add_Button();
		WebDriverWait add_user_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		add_user_wait.until(ExpectedConditions.urlContains("saveSystemUser"));
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("saveSystemUser"), "The URL does not contains saveSystemUser");
		Thread.sleep(1000);

	}

	@Test(priority=10)
	public void Verify_Add_User_fields_are_Visible() {

		WebElement user_role = driver.findElement(By.xpath("//label[text()=\"User Role\"]"));
		Assert.assertTrue(user_role.isDisplayed(), "The user Role is not Displayed in the Add User page.");

		WebElement emp_name = driver.findElement(By.xpath("//label[text()=\"Employee Name\"]"));
		Assert.assertTrue(emp_name.isDisplayed(), "The Employee Name is not Displayed in the Add User page.");

		WebElement status = driver.findElement(By.xpath("//label[text()=\"Status\"]"));
		Assert.assertTrue(status.isDisplayed(), "The Status is not Displayed in the Add User page.");

		WebElement username = driver.findElement(By.xpath("//label[text()=\"Username\"]"));
		Assert.assertTrue(username.isDisplayed(), "The username is not Displayed in the Add User page.");

		WebElement password = driver.findElement(By.xpath("//label[text()=\"Password\"]"));
		Assert.assertTrue(password.isDisplayed(), "The Password is not Displayed in the Add User page.");

		WebElement conf_password = driver.findElement(By.xpath("//label[text()=\"Confirm Password\"]"));
		Assert.assertTrue(conf_password.isDisplayed(), "The Confirm Password is not Displayed in the Add User page."); 

		WebElement password_inf_txt = driver.findElement(By.xpath("//p[@class=\"oxd-text oxd-text--p user-password-hint\"]"));
		Assert.assertTrue(password_inf_txt.isDisplayed(), "The password information message  is not Displayed in the Add User page.");
		String password_info_txt = password_inf_txt.getText();
		System.out.println(password_info_txt);
		System.out.println();

		WebElement cancel_btn = driver.findElement(By.xpath("//button[text()=\" Cancel \"]"));
		Assert.assertTrue(cancel_btn.isDisplayed(), "The Cancel button is not Displayed in the Add User page.");

		WebElement save_btn = driver.findElement(By.xpath("//button[text()=\" Save \"]"));
		Assert.assertTrue(save_btn.isDisplayed(), "The Save button is not Displayed in the Add User page.");

		WebElement OrangeHRM_link = driver.findElement(By.xpath("//a[text()=\"OrangeHRM, Inc\"]"));
		Assert.assertTrue(OrangeHRM_link.isDisplayed(), "The OrangeHRM,Inc link is not Displayed in the Add User page.");


	}

	@Test(priority=11)
	public void Verify_Add_Users_Functionality_with_ValidCredentials() throws InterruptedException {

		AdminPage ap = new AdminPage(driver);

		//Clicking User Role
		WebElement click_user_role_dropdoen = driver.findElement(By.xpath("(//i[@class=\"oxd-icon bi-caret-down-fill oxd-select-text--arrow\"])[1]"));
		Assert.assertTrue(click_user_role_dropdoen.isDisplayed(), "User Role is not displayed");
		click_user_role_dropdoen.click();


		//Select ESS
		WebDriverWait click_ess = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			click_ess.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//div[@role='option']//span[text()='ESS']"))); 
			WebElement ess = driver.findElement(By.xpath("//div[@role='option']//span[text()='ESS']"));
			Assert.assertEquals("ESS", ess.getText());
			ap.Select_Ess();

		} catch (TimeoutException e) {
			Assert.fail("The User Role does not have ESS option.");
		}
		Thread.sleep(1000);


		//To Enter and Choose the Employee Name
		WebDriverWait empName = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement empInput = empName.until(
				ExpectedConditions.elementToBeClickable(
						By.xpath("//input[@placeholder='Type for hints...']")
						)
				);
		Assert.assertTrue(empInput.isDisplayed(), "The input field is not displayed.");

		//To enter half name to check whether the name is visible or not
		empInput.sendKeys("James Butl");

		Thread.sleep(3000);

		By suggestions = By.xpath("//div[@role='listbox']//div");

		// Wait until suggestions are visible
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(suggestions));

		//  Click first suggestion
		driver.findElements(suggestions).get(0).click();

		Thread.sleep(1000);

		//To Click the Status arrow icon in Add User Page
		ap.Click_StatusArrow_in_AddUserPage();
		Thread.sleep(1000);

		//Select Enabled
		WebDriverWait select_enabled = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			select_enabled.until(ExpectedConditions.elementToBeClickable(
					By.xpath("(//div[@role='option']//span[text()='Enabled'])[1]"))); 

			WebElement enabled = driver.findElement(By.xpath("(//div[@role='option']//span[text()='Enabled'])[1]"));
			Assert.assertTrue(enabled.isDisplayed(), "The Status does not have Enabled option.");


			ap.Click_Enabled_in_Status_Dropdown();

		} catch (TimeoutException e) {

		}
		Thread.sleep(1000);

		//Enter USer name in Add USer
		ap.Click_userName_In_AddUser("james123");
		Thread.sleep(1000);

		//Enter password  in Add USer
		ap.Click_pwd_In_AddUser("james123");
		Thread.sleep(3000);

		//Enter conf password  in Add USer
		ap.Click_Conf_pwd_In_AddUser("james123");
		Thread.sleep(3000);

		ap.Click_Save_btn();
		Thread.sleep(4000);

		// To get the Admin text in the Admin page
		WebDriverWait Admin_wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		Admin_wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()=\"Admin\"]")));
	}

	@Test(priority=12)
	public void Verify_Check_Added_User() {


		WebElement user_check = driver.findElement(By.xpath("//div[text()=\"james123\"]"));

		WebDriverWait user_check_wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		user_check_wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()=\"james123\"]")));

		Actions a = new Actions(driver);
		a.scrollToElement(user_check);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		Assert.assertTrue(user_check.isDisplayed(), "The created user is not displayed.");
	}
	
	@Test(priority=13)
	public void Verify_AlreadyExist_username() throws InterruptedException {
		
		AdminPage ap = new AdminPage(driver);
			
		WebElement click_add_btn = driver.findElement(By.xpath("//button[text()=\" Add \"]"));
		click_add_btn.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement addUserHeader = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//h6[text()='Add User']")
		        )
		);

		Assert.assertTrue(addUserHeader.isDisplayed(),
		        "Add User page is not displayed");
		
		
		//Enter USer name in Add USer
		ap.Click_userName_In_AddUser("james123");
		Thread.sleep(1000);
		
		WebElement alreadyExist_ele = driver.findElement(By.xpath("//span[text()=\"Already exists\"]"));
		Assert.assertTrue(alreadyExist_ele.isDisplayed(), 
				"Already exist is not displayed when we enter same username which already created.");

		ap.Click_Save_btn();
		Thread.sleep(4000);		
		
	}
	
	@Test(priority=14)
	public void Verify_Empty_Credentials_in_Add_Users() throws InterruptedException {
		AdminPage ap = new AdminPage(driver);
			
		ap.Clear_userName_In_AddUser();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement save_btn = driver.findElement(By.xpath("//button[text()=\" Save \"]"));
		save_btn.click();
//		ap.Click_Save_btn();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
		String req = driver.getPageSource();
		Assert.assertTrue(req.contains("Required"), "This page not contains Required.");
	
	}
	
	@Test(priority=15)
	public void Verify_Job_fields() {
		
		driver.navigate().refresh();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement job = driver.findElement(By.xpath("//span[text()=\"Job \"]"));
		wait.until(ExpectedConditions.elementToBeClickable(job));
		job.click();

		
		
		//Expected Menus
		String[] expected_menus = {"Job Titles","Pay Grades","Employment Status","Job Categories","Work Shifts"};
		
		//Actual Menus
		List<WebElement> menu_elements = driver.findElements(By.xpath("//a[@class=\"oxd-topbar-body-nav-tab-link\"]"));
		
		
		List<String> actual_menus =new java.util.ArrayList<>();
		
		for(WebElement menus : menu_elements) {
			actual_menus.add(menus.getText().trim());
			System.out.println(menus.getText());		
		}
		System.out.println();
		
		//Assertion
		for(String expected_menu : expected_menus) {
			Assert.assertTrue(actual_menus.contains(expected_menu),expected_menu+"Menu is Not Displayed.");
		}
		
		
	}
	

	
	
	
	
	
	



}