import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.testng.Assert;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class FormTestPage {

    public FormTestPage open() {
        Selenide.open("https://rahulshettyacademy.com/client/#/auth/login");
        return this;
    }

    public SelenideElement registerButton() {
        return $("a[routerlink='/auth/register']");
    }

    public SelenideElement firstName() {
        return $("input[formcontrolname='firstName']");
    }

    public SelenideElement lastName() {
        return $("input[formcontrolname='lastName']");
    }

    public SelenideElement userEmail() {
        return $("input[formcontrolname='userEmail']");
    }


    public SelenideElement userMobile() {
        return $("input[formcontrolname='userMobile']");
    }


    public SelenideElement occupation() {
        return $("select[formcontrolname='occupation']");
    }

    public SelenideElement genre() {
        return $("input[type='radio'][formcontrolname='gender'][value='Male']");
    }

    public void assertUrl(String expectedUrl) {
        String url = WebDriverRunner.url();
        Assert.assertEquals(url, expectedUrl);
    }



}
