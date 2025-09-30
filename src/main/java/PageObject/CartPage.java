package PageObject;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import AbstractComponents.AbstractComponents;
import InputData.TestInput;

public class CartPage extends AbstractComponents {

	public CartPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "div[class='ng-star-inserted'] button[type='button']")
	WebElement cartProceed;

	@FindBy(css = "button[data-test='proceed-2']")
	WebElement signInProceed;

	@FindBy(css = "button[data-test='proceed-3']")
	WebElement billAddressProceed;

	@FindBy(css = "select[id='payment-method']")
	WebElement paymentMethod;

	@FindBy(css = "button[data-test='finish']")
	WebElement confirm;

	@FindBy(css = "div[class*='alert'] div")
	WebElement paymentSuccessful;

	By isVisiblePaymentSuccessful = By.cssSelector("div[class*='alert'] div");

	@FindBy(css = "div[id='order-confirmation']")
	WebElement orderSuccessful;

	By isVisibleorderSuccessful = By.cssSelector("div[id='order-confirmation']");

	@FindBy(css = "span[class='product-title']")
	List<WebElement> inCartProducts;

	public List<String> productVerification(TestInput input) throws InterruptedException {
		waitForCartProductsToLoad(By.cssSelector("span.product-title"));

		List<String> missingProducts = new ArrayList<>();
		List<String> foundProducts = new ArrayList<>();

		for (WebElement inCartProduct : inCartProducts) {
			foundProducts.add(inCartProduct.getText().trim());
		}
		
		for (String addToCart : input.getAddToCart()) {
			boolean matchFound = false;
			for (String foundProduct : foundProducts) {
				if (foundProduct.equalsIgnoreCase(addToCart.trim())) {
					matchFound = true;
					break;
				}
			}
			if (!matchFound) {
				missingProducts.add(addToCart);
			}
		}
		return missingProducts;
	}

	public void proceedButtons(TestInput input) throws InterruptedException {
		isClickable(cartProceed);
		cartProceed.click();
		isClickable(signInProceed);
		signInProceed.click();
		isClickable(billAddressProceed);
		billAddressProceed.click();

		isClickable(paymentMethod);
		paymentMethod.click();
		customWait(2);
		Select paymentType = new Select(paymentMethod);
		paymentType.selectByVisibleText(input.getDeliveryMode());
		confirm.click();
	}

	public String paymentMessageConfirmation() throws InterruptedException {
		isVisible(isVisiblePaymentSuccessful);
		String paymentsuccessfulMessage = paymentSuccessful.getText();
		isClickable(confirm);
		confirm.click();
		return paymentsuccessfulMessage;
	}

	public String orderMessageConfirmation() throws InterruptedException {
		isVisible(isVisibleorderSuccessful);
		String ordersuccessfulMessage = orderSuccessful.getText();
		int trimInVoice = ordersuccessfulMessage.indexOf("INV-");
		String trimmedMessage = ordersuccessfulMessage.substring(0, trimInVoice).trim();
		return trimmedMessage;
	}
}
