package pomm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_001 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");
		Home hp=new Home(driver);
		hp.getLoginLink();
		Login l=new Login(driver);
		l.getEmailTextfield().sendKeys("dibya1@gmai.com");
		l.getPasswordTextfield().sendKeys("Dibya@1234");
		l.getLoginButton().click();
	}
}
