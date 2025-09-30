package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import AbstractComponents.AbstractComponents;
import InputData.TestInput;

public class RegisterAccountPage extends AbstractComponents{

	public RegisterAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css = "input[id='first_name']")
	WebElement firstName;

	@FindBy(css = "input[id='last_name']")
	WebElement lastName;

	@FindBy(css = "input[id='dob']")
	WebElement dob;

	@FindBy(css = "input[id='street']")
	WebElement street;

	@FindBy(css = "input[id='postal_code']")
	WebElement pin;

	@FindBy(css = "input[id='city']")
	WebElement city;

	@FindBy(css = "input[id='state']")
	WebElement state;

	@FindBy(css = "select[id='country']")
	WebElement countrySelectButton;

	@FindBy(css = "input[id='phone']")
	WebElement phone;

	@FindBy(css = "input[id='email']")
	WebElement emailID;

	@FindBy(css = "input[id='password']")
	WebElement password;
	
	@FindBy(css = "*[href = '/auth/register']")
	WebElement registerYourAccount;

	@FindBy(css = "form button[class='btnSubmit mb-3']")
	WebElement submit;
	
	@FindBy(css = "a[href='/auth/login']")
	WebElement signInLink;
	
	public void webSite() {
		driver.get("https://practicesoftwaretesting.com/auth/login");
		registerYourAccount.click();
	}
	
	public SignInPage form(TestInput input) throws InterruptedException {
		webSite();
		firstName.sendKeys(input.getFirstName());
		lastName.sendKeys(input.getLastName());
		dob.sendKeys(input.getDob());
		street.sendKeys(input.getStreet());
		pin.sendKeys(input.getPostalCode());
		city.sendKeys(input.getCity());
		state.sendKeys(input.getState());
		
		countrySelectButton.click();
		Select country = new Select(countrySelectButton);
		country.selectByValue(input.getCountry());
		
		phone.sendKeys(input.getPhone());
		scrollToBottom();
		emailID.sendKeys(input.getEmailAddress());
		password.sendKeys(input.getPassword());
		submit.click();
		
		scrollToTop();
		signInLink.click();
		customWait(2);
		
		SignInPage logIn = new SignInPage(driver);
		return logIn;
	}

}
