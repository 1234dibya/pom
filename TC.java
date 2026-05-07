package pomm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Home_page hp=new Home_page(driver);
		hp.getLoginLink().click();
		Log_in l=new Log_in(driver);
		l.getEmailTextfield().sendKeys("dibya@12345678");
		l.getPasswordTextfield().sendKeys("Dfghjkls@1234");
		l.getLoginButton().click();
	}
}
