package test.PlaywrightAssignment;



	import com.microsoft.playwright.*;
import com.microsoft.playwright.options.SelectOption;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

	public class InputFormSubmitPlaywright {

	    public static void main(String[] args) {

	        try (Playwright playwright = Playwright.create()) {

	            Browser browser = playwright.chromium().launch(
	                    new BrowserType.LaunchOptions().setHeadless(false)
	            );

	            BrowserContext context = browser.newContext();
	            Page page = context.newPage();

	            // 1️⃣ Open Selenium Playground
	            page.navigate("https://www.testmuai.com/selenium-playground/");

	            // Click “Input Form Submit”
	            page.click("text=Input Form Submit");

	            // 2️⃣ Click Submit without filling form
	            page.click("button:has-text('Submit')");

	            // 3️⃣ Assert error message (HTML5 validation message)
	            Locator nameField = page.locator("#name");
	            String validationMessage = nameField.evaluate("el => el.validationMessage").toString();

	            if (!validationMessage.contains("Please fill")) {
	                throw new RuntimeException("Validation message not displayed!");
	            }

	            System.out.println("✔ Error message displayed: " + validationMessage);

	            // 4️⃣ Fill all required fields
	            page.fill("#name", "John Doe");
	            page.fill("#inputEmail4", "john.doe@test.com");
	            page.fill("#inputPassword4", "Password123");
	            page.fill("#company", "Test Company");
	            page.fill("#websitename", "https://example.com");

	            // 5️⃣ Select “United States” from Country dropdown by text
	            page.selectOption("select[name='country']", 
	                    new SelectOption().setLabel("United States"));

	            page.fill("#inputCity", "New York");
	            page.fill("#inputAddress1", "123 Main Street");
	            page.fill("#inputAddress2", "Apt 4B");
	            page.fill("#inputState", "NY");
	            page.fill("#inputZip", "10001");

	            // 6️⃣ Click Submit
	            page.click("button:has-text('Submit')");

	            // 7️⃣ Validate success message
	            Locator successMessage = page.locator(".success-msg");

	            assertThat(successMessage)
	                    .hasText("Thanks for contacting us, we will get back to you shortly.");

	            System.out.println("✔ Success message validated successfully!");

	            browser.close();
	        }
	    }
	}
