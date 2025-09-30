package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import AbstractComponents.AbstractComponents;
import InputData.TestInput;

public class SignInPage extends AbstractComponents{

	public SignInPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css = "input[id='email']")
	WebElement email;
	
	@FindBy(css = "input[id='password']")
	WebElement password;
	
	@FindBy(css = "input[class='btnSubmit']")
	WebElement logInButton;
	
	public CatalogPage logInPage(TestInput input) throws InterruptedException {
		email.sendKeys(input.getEmailAddress());
		password.sendKeys(input.getPassword());
		customWait(2);
		logInButton.click();
		customWait(2);
		
		CatalogPage catalogList = new CatalogPage(driver);
		return catalogList;
	}
}
