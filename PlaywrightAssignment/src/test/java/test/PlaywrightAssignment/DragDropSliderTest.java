package test.PlaywrightAssignment;
import com.microsoft.playwright.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DragDropSliderTest {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

            BrowserContext context = browser.newContext();
            Page page = context.newPage();

            // 1️ Open Selenium Playground
            page.navigate("https://www.testmuai.com/selenium-playground/");

            // Click “Drag & Drop Sliders”
            page.click("text=Drag & Drop Sliders");

            // 2️ Locate slider with default value 15
            Locator slider = page.locator("input[value='15']");

            // 3️ Set slider value to 95 using JavaScript
            page.evaluate("(slider) => slider.value = 95", slider);

            // Trigger change event (important for UI update)
            page.evaluate("(slider) => slider.dispatchEvent(new Event('change', { bubbles: true }))", slider);

            // 4️ Validate the range value shows 95
            Locator rangeValue = page.locator("#rangeSuccess");

            assertThat(rangeValue).hasText("95");

            System.out.println("✔ Slider successfully moved to 95");

            browser.close();
        }
    }
}
