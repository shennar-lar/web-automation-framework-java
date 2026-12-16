import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TempKoelCheck {
    public void testKoelLogin(WebDriver driver) throws InterruptedException {
        driver.findElement(By.xpath("/html/body/div[1]/div/form/input[1]")).sendKeys("user@koel.test");
        Thread.sleep(3000);
        driver.findElement(By.xpath("/html/body/div[1]/div/form/button")).click();
    }
}
