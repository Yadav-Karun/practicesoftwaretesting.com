package AutomationTestCases;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import InputData.TestInput;
import PageObject.CartPage;
import PageObject.CatalogPage;
import PageObject.RegisterAccountPage;
import PageObject.SignInPage;
import TestComponents.BaseTest;

public class ToolShop_Automation extends BaseTest {

	@Test(dataProvider = "sendData")
	public void ToolShopTesting(TestInput input) throws IOException, InterruptedException {
		RegisterAccountPage registrationForm = launchApplication();
		SignInPage signIn = registrationForm.form(input);
		CatalogPage catalog = signIn.logInPage(input);

		List<String> catalogMissingProduct = catalog.handTool(input);
		Assert.assertTrue(catalogMissingProduct.isEmpty(), "Products not found: " + catalogMissingProduct);
		
		CartPage cart = catalog.goToCart();
		List<String> inCartMissingProduct = cart.productVerification(input);
		Assert.assertTrue(inCartMissingProduct.isEmpty(), "Products not found in inCart : " + inCartMissingProduct);
		cart.proceedButtons(input);
		
		String paymentMessage = cart.paymentMessageConfirmation();
		Assert.assertEquals(paymentMessage, input.getPaymentSuccessful());
		String orderConfirmation = cart.orderMessageConfirmation();
		Assert.assertEquals(orderConfirmation, input.getOrderSuccessful());
	}

	@DataProvider()
	public Object[][] sendData() throws IOException {
		List<TestInput> data = getJsonData(System.getProperty("user.dir") + File.separator + "src" + File.separator
				+ "test" + File.separator + "java" + File.separator + "InputData" + File.separator + "Input.json");
		Object[][] result = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			result[i][0] = data.get(i);
		}
		return result;
	}
}
