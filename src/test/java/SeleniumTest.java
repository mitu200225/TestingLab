
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SeleniumTest {

    WebDriver driver;
    WebDriverWait wait;

    String username = "user" + System.currentTimeMillis();
    String password = "pass123";

    @BeforeTest
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com/");
    }

    @Test(priority = 1)
    public void userRegistration() {

        driver.findElement(By.id("signin2")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        driver.findElement(By.id("sign-username")).sendKeys(username);

        driver.findElement(By.id("sign-password")).sendKeys(password);

        driver.findElement(By.xpath("//button[text()='Sign up']")).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println("Signup Alert: " + alert.getText());

        alert.accept();
    }

    @Test(priority = 2)
    public void login() throws InterruptedException {

        driver.findElement(By.id("login2")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        driver.findElement(By.id("loginusername")).sendKeys(username);

        driver.findElement(By.id("loginpassword")).sendKeys(password);

        driver.findElement(By.xpath("//button[text()='Log in']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

        String welcomeText = driver.findElement(By.id("nameofuser")).getText();

        System.out.println("Login Successful: " + welcomeText);

        Assert.assertTrue(welcomeText.contains(username));
    }

    @Test(priority = 3)
    public void addProductsToCart() throws InterruptedException {


        addProduct("Laptops", "Sony vaio i5");
        addProduct("Laptops", "Sony vaio i5");
        addProduct("Laptops", "Sony vaio i5");

        addProduct("Monitors", "Apple monitor 24");
        addProduct("Monitors", "ASUS Full HD");

        addProduct("Phones", "Samsung galaxy s6");
        addProduct("Phones", "Nokia lumia 1520");
        addProduct("Phones", "HTC One M9");
    }

    @Test(priority = 4)
    public void cartAndCheckout() throws InterruptedException {

        driver.findElement(By.id("cartur")).click();

        Thread.sleep(3000);

        List<WebElement> cartProducts =
                driver.findElements(By.xpath("//tr[@class='success']"));

        System.out.println("Total Products in Cart: " + cartProducts.size());

        Assert.assertEquals(cartProducts.size(), 8);

        driver.findElement(By.xpath("//button[text()='Place Order']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        driver.findElement(By.id("name")).sendKeys("Tahera Jannat");

        driver.findElement(By.id("country")).sendKeys("Bangladesh");

        driver.findElement(By.id("city")).sendKeys("Dhaka");

        driver.findElement(By.id("card")).sendKeys("123456789");

        driver.findElement(By.id("month")).sendKeys("May");

        driver.findElement(By.id("year")).sendKeys("2026");

        driver.findElement(By.xpath("//button[text()='Purchase']")).click();

        WebElement confirmation =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='sweet-alert  showSweetAlert visible']/p")
                ));

        System.out.println("ORDER CONFIRMATION:");
        System.out.println(confirmation.getText());

        driver.findElement(By.xpath("//button[text()='OK']")).click();
    }

    @Test(priority = 5)
    public void sendContactMessage() {

        driver.findElement(By.xpath("//a[text()='Contact']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("recipient-email")));

        driver.findElement(By.id("recipient-email"))
                .sendKeys("test@gmail.com");

        driver.findElement(By.id("recipient-name"))
                .sendKeys("Tahera");

        driver.findElement(By.id("message-text"))
                .sendKeys("This is a Selenium automation test message.");

        driver.findElement(By.xpath("//button[text()='Send message']")).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println("Contact Alert: " + alert.getText());

        alert.accept();
    }

    public void addProduct(String category, String productName)
            throws InterruptedException {

        driver.findElement(By.xpath("//a[text()='Home ']")).click();

        Thread.sleep(2000);

        driver.findElement(By.linkText(category)).click();

        Thread.sleep(2000);

        driver.findElement(By.linkText(productName)).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[text()='Add to cart']")).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println(productName + " Added: " + alert.getText());

        alert.accept();

        Thread.sleep(2000);
    }

    @AfterTest
    public void tearDown() {

        driver.quit();
    }
}