package PageObject;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import AbstractComponents.AbstractComponents;
import InputData.TestInput;

public class CatalogPage extends AbstractComponents {

	public CatalogPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "a[data-test='nav-categories']")
	WebElement categoriesButton;

	@FindBy(css = "ul[class='dropdown-menu show'] li")
	List<WebElement> CategoriesList;

	@FindBy(css = "button[id='btn-add-to-cart']")
	WebElement addToCartButton;

	@FindBy(css = "h5[class='card-title']")
	List<WebElement> allProduct;

	@FindBy(xpath = "//span[@id='lblCartCount'] /ancestor::a")
	WebElement cartButton;

	public void categoriesList(TestInput input) throws InterruptedException {
		customWait(2);
		categoriesButton.click();
		for (WebElement categoriesItem : CategoriesList) {
			String itemName = categoriesItem.getText();
			if (itemName.contains(input.getCategories())) {
				categoriesItem.click();
			}
		}
	}

	public List<String> handTool(TestInput input) throws InterruptedException {
		categoriesList(input);

		isVisible(By.cssSelector("h5[class='card-title']"));
		List<String> missingProducts = new ArrayList<>();

		for (String jsonProduct : input.getAddToCart()) {
			boolean found = false;

			// Refresh product list each iteration
			List<WebElement> productTitles = allProduct;

			for (WebElement title : productTitles) {
				String productName = title.getText();

				if (productName.equalsIgnoreCase(jsonProduct)) {
					scrollIntoView(title);

					// safer: click the parent card using JS
					WebElement card = title.findElement(By.xpath("./ancestor::a"));
					clickWithJS(card);

					// wait for add-to-cart and click
					isClickable(addToCartButton);
					addToCartButton.click();

					// go back and wait again for titles
					driver.navigate().back();
					isVisible(By.cssSelector("h5.card-title"));

					found = true;
					break;
				}
			}

			if (!found) {
				missingProducts.add(jsonProduct);
			}
		}
		return missingProducts;
	}

	public CartPage goToCart() {
		isInvisible(By.cssSelector("div[id='toast-container']"));
		isClickable(cartButton);
		cartButton.click();

		CartPage inCart = new CartPage(driver);
		return inCart;
	}
}
