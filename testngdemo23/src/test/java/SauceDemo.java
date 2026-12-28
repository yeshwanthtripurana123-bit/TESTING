import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SauceDemo {
    
WebDriver driver;
ChromeOptions options = new ChromeOptions();
options.addArguments("--remote-allow-origins=*");
options.addArguments("--incognito");
options.addArguments("--window-size=1920,1080");


driver = new ChromeDriver(options);

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://www.saucedemo.com/");

driver.findElement(By.id("user-name")).sendKeys("standard_user");
driver.findElement(By.id("password")).sendKeys("secret_sauce");
driver.findElement(By.id("login-button")).click();



}
