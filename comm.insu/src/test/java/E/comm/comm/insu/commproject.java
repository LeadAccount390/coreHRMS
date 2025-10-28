package E.comm.comm.insu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class commproject {
	void link()
	{
		WebDriver browser = new FirefoxDriver();
		browser.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		String title = browser.getTitle();
		System.out.println(title);
		if(title.equals("nopCommerce demo store. Login"))
		{
			System.out.println("Title page verified successfully");
		}
		else
		{
			System.out.println("Title page not verified successfully");
		}
		browser.findElement(By.xpath("//*[@id=\"Email\"]")).getText();
		browser.findElement(By.xpath("//*[@id=\"Password\"]")).getText();
		browser.findElement(By.xpath("/html/body/div[6]/div/div/div/div/div[2]/div[1]/div/form/div[3]/button")).click();
		browser.findElement(By.xpath("/html/body/div[3]/nav/div/ul/li[3]/a"));
		browser.close();
		
		
		
	}

	public static void main(String[] args) {
		commproject cap = new commproject();
		cap.link();
		
	

	}

}
