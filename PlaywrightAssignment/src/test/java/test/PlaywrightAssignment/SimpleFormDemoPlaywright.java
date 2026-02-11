package test.PlaywrightAssignment;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Playwright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SimpleFormDemoPlaywright {
    public static void main(String[] args) throws InterruptedException {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

            BrowserContext context = browser.newContext();
            Page page = context.newPage();

            // 1. Open Selenium Playground
            page.navigate("https://www.testmuai.com/selenium-playground/");

            // 2. Click "Simple Form Demo"
            page.click("text=Simple Form Demo");

            // 3. Validate URL contains "simple-form-demo"

            // 4. Create String variable
            String message = "Welcome to TestMu AI";
            
            Thread.sleep(3000);

            // 5. Enter value in textbox
            page.fill("#user-message", message);

            // 6. Click "Get Checked Value"
            page.click("#showInput");

            // 7. Validate displayed message
            Locator displayedMessage = page.locator("#message");
            assertThat(displayedMessage).hasText(message);

            System.out.println("Test Passed Successfully!");

            browser.close();
        }
    }
}
