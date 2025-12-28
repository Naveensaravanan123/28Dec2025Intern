package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {
	
	
	private WebDriver driver;
	
	public AdminPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//Admin button 
	By btn_Admin = By.xpath("//span[text()=\"Admin\"]");
	
	//More button in header
	By btn_More = By.xpath("(//span[@class=\"oxd-topbar-body-nav-tab-item\"])[5]");
	
	//Dropdown button in System Users
	By btn_dropdown_in_systemUsers = By.xpath("(//div[@class=\"--toggle\"])[2]");
	
	
	
	//Add+ Users
	// Add Employee +
		By btn_Add = By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]");
		//User Role
		By user_role_icon = By.xpath("(//i[@class=\"oxd-icon bi-caret-down-fill oxd-select-text--arrow\"])[1]");

		//Select ESS
		By select_ess = By.xpath("//div[@role='option']//span[text()='ESS']");

		//Employee Name
		By txt_employee_name = By.xpath("//input[@placeholder=\"Type for hints...\"]");

		//Status arrow in Add User page
		By click_s_arrow_in_AddUser = By.xpath("(//i[@class=\"oxd-icon bi-caret-down-fill oxd-select-text--arrow\"])[2]");
		
		//Click Enabled
		By click_Enabled_in_Status = By.xpath("(//div[@role='option']//span[text()='Enabled'])[1]");

		//Enter Username
		By txt_usname = By.xpath("(//input[@class=\"oxd-input oxd-input--active\"])[2]");

		//Enter password
		By txt_pswd = By.xpath("(//input[@class=\"oxd-input oxd-input--active\"])[2]");

		//Conf pwd
		By txt_conf_pwd = By.xpath("(//input[@type=\"password\"])[2]");

		//Save button
		By btn_save = By.xpath("//button[text()=\" Save \"]");
	
	
	
	
	
	//Admin button
	public void Click_Admin_btn() {
		driver.findElement(btn_Admin).click();
	}
	//More button
	public void Click_More_btn() {
		driver.findElement(btn_More).click();
	}
	//Dropdown button in System Users
	public void Click_Dropdown_btn_in_systemUsers() {
		driver.findElement(btn_dropdown_in_systemUsers).click();
	}
	
	
	
	//Add Employee Button +
	public void Click_Add_Button() {
		driver.findElement(btn_Add).click();
	}
	//Click User Role icon
	public void Click_UserRole_Icon() {
		driver.findElement(user_role_icon).click();
	}
	//Select ESS
	public void Select_Ess() {
		driver.findElement(select_ess).click();
	}

	//Enter Employee Name
	public void Enter_Employee_Name(String ename) {
		driver.findElement(txt_employee_name).sendKeys(ename);
	}

	//Click Status Dropdown in Add User Page
	public void Click_StatusArrow_in_AddUserPage() {
		driver.findElement(click_s_arrow_in_AddUser).click();
	}
	
	//Click Enabled in Status DropDown
	public void Click_Enabled_in_Status_Dropdown() {
		driver.findElement(click_Enabled_in_Status).click();
	}

	//Enter Username
	public void Click_userName_In_AddUser(String usname) {
		driver.findElement(txt_usname).sendKeys(usname);
	}
	//Enter Password
	public void Click_pwd_In_AddUser(String pwd) {
		driver.findElement(txt_pswd).sendKeys(pwd);
	}
	//Enter Conf Password
	public void Click_Conf_pwd_In_AddUser(String cnf_pwd) {
		driver.findElement(txt_conf_pwd).sendKeys(cnf_pwd);
	}
	//Save Button
	public void Click_Save_btn() {
		driver.findElement(btn_save).click();
	}
	
	//Enter Username
	public void Clear_userName_In_AddUser() {
		driver.findElement(txt_usname).clear();
	}

}