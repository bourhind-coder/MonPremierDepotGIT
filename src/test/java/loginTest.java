import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class loginTest {

    @Test
    public void validlogintest(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        String urlobtenu = driver.getCurrentUrl();
        String urlattendu = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
        Assertions.assertEquals(urlobtenu,urlattendu," ");

        driver.quit();

    }

    @Test
    public void validEcheclogintest(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://login.salesforce.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(By.id("username")).sendKeys("Admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.id("Login")).click();
        String msgobtenu =  driver.findElement(By.id("error")).getText();
        String msgattendu = "Erreur : Vérifiez votre nom d'utilisateur et votre mot de passe. Si vous ne parvenez toujours pas à vous connecter, contactez votre administrateur Salesforce.";
        Assertions.assertEquals(msgobtenu,msgattendu,"les msg sont diff");

        driver.quit();

    }
}
