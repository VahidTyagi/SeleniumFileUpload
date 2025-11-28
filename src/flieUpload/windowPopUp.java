package flieUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowPopUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 System.setProperty("webdriver.chrome.driver", "C:/driver/chromedriver.exe");
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        
	        //driver.get("http://the-internet.herokuapp.com/"); => selenium not found this
	        // because isme koi html code nii hain ye direct window pop up hain 
	        // javascript alert alag hote hain 
	        
	        driver.get("http://admin:admin@the-internet.herokuapp.com/");
	        driver.findElement(By.linkText("Basic Auth")).click();

	}

}
