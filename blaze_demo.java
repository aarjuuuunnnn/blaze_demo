package dropdown_handiling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class blaze_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://blazedemo.com/");
Select departure=new Select(driver.findElement(By.name("fromPort")));
departure.selectByIndex(1);
Select destination =new Select(driver.findElement(By.name("toPort")));
destination.selectByIndex(3);
	}

}
