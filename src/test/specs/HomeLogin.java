import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Collection;
import java.util.List;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
public class HomeLogin {


    @Test
    public void loginTest() {


        open("https://rahulshettyacademy.com/client/#/auth/login");
        String url = WebDriverRunner.url();

        Assert.assertEquals(url, "https://rahulshettyacademy.com/client/#/auth/login");

        String title = title();
        Assert.assertEquals(title, "Let's Shop");


    }


    //ESTE TEST NO FUNCIONA PORQUE ESA PAGINA NO FUNCIONA PERO ASI SE HARIA
    public void testInteractingWithElements() {
        open("https://practice.automationbro.com/");

        //By id
        $(By.id("get-started")).click();//se hace con el simbolo pesos
        //verify url contains
        String url = WebDriverRunner.url();
        Assert.assertTrue(url.contains("get-starated"));
    }

    @Test
    public void testInteractingWithElementsSecond() {
        open("https://practice-automation.com/");
        String url = WebDriverRunner.url();

        //Verify By id cssSelector
        $("h1")//AQUI NO SE LE INDICO QUE TRABAJA CON CSS SELECTOR PORQUE EL POR DEFECTO UTILIZA CSS SELECTOR SI ES XPATH HAY QUE SER ESPECIFICO O CON ID
                .shouldHave(text("Welcome to your software automation practice website!"));


        $(By.xpath("//*[@id=\"post-36\"]/div/div[2]/div/div[1]/figure[1]/picture/img"))
                .should(be(visible));




    }


    @Test
    public void testMultipleElements() {


        open("https://rahulshettyacademy.com/");
        String url = WebDriverRunner.url(); //simplemente captura la url actual para almacenarlo y poderlo reutilizar
        List<String> expectedLinks = List.of("All-Access", "Learning Paths", "Mentorship", "AI Learning Path NEW",
                "Practice", "Meet ups", "Contact Us");


//        ElementsCollection linkList = $$("div.items-center > a, div.items-center > button");
        ElementsCollection linkList = $$("div.items-center.space-x-4.text-sm > a,"+
                "div.items-center.space-x-4.text-sm > button"); //EL $$ SE UTILIZA CUANDO VOY A OBTENER MULTIPLES ELLEMENTOS

        System.out.println(linkList.texts());

//        linkList.shouldHave(CollectionCondition.texts(expectedLinks));//esta es otra forma HAER LA ASSERTION CON SELENIDE
        //PORQUE TIENE POR DEFECTO REINTENTOS Y CAPACIDADES DE PESO
        List<String> linkListText = linkList.texts().stream()
                .map(text -> text
                        .replace("\n", " ")
                        .replaceAll("\\s+", " ")
                        .trim()
                )
                .toList();

        //assertion
        Assert.assertEquals(linkListText, expectedLinks);


    }

}

