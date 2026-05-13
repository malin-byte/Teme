package Tema8;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginServiceTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testLogin() {
        Tema8.User user = new Tema8.User("tomsmith", "SuperSecretPassword!");

        //Name si password nu sunt null
        Assert.assertNotNull(user.getUsername(), "Username-ul este null!");
        Assert.assertNotNull(user.getPassword(), "Password-ul este null!");

        //Valorile
        Assert.assertEquals(user.getUsername(), "tomsmith", "Username-ul nu este corect!");
        Assert.assertEquals(user.getPassword(), "SuperSecretPassword!", "Password-ul nu este corect!");

        //Login Services
        Tema8.LoginService loginService = new Tema8.LoginService();
        loginService.login(user);

        System.out.println("Test trecut cu succes!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
