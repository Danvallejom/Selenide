import com.codeborne.selenide.As;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;


public class HomeTest {

    @Test
    public void testPageUrlAndTitle() {

        //COMANDOS    mvn test -D selenide.browser=firefox -D test=HomeTest

        open("https://rahulshettyacademy.com/");
        String url = WebDriverRunner.url(); //simplemente captura la url actual para almacenarlo y poderlo reutilizar

        Assert.assertEquals(url, "https://rahulshettyacademy.com/");

        String title = title();
        Assert.assertEquals(title, "Rahul Shetty Academy | QA Automation, Playwright, AI Testing & QA Online Training");

    }

}
