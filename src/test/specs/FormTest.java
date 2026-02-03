import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;


public class FormTest {

    FormTestPage formTestPage = new FormTestPage();


    @Test
    public void testFormFields() {

        open("https://rahulshettyacademy.com/client/#/auth/login");
        String url = WebDriverRunner.url();


        Assert.assertEquals(url, "https://rahulshettyacademy.com/client/#/auth/login");
        String title = title();
        Assert.assertEquals(title, "Let's Shop");


        $("a[routerlink='/auth/register']").click();
        SelenideElement element = $("h1");
        System.out.println(element.text());
        $("h1").shouldHave(text("Practice Website for Rahul Shetty Academy Students"));


        $("input[formcontrolname='firstName']").val("Rodolfo");
        $("input[formcontrolname='lastName']").val("Aicardi");
        $("input[formcontrolname='userEmail']").val("rodolfo@gmail.com");
        $("input[formcontrolname='userMobile']").val("3128569547");
        $("select[formcontrolname='occupation']").selectOption("Engineer");
        $("input[type='radio'][formcontrolname='gender'][value='Male']").click();


        //ENSAYO DE TUTORIAL QUE VI EL ARMA LOS CSS DE ESTA FORMA LA PAGINA ESTA CAIDA POR ESO NO PUDE ENSAYAR
//        $(".support-name input").val("Luffy");
//        $(".support-email input").val("luffy@gmail.com");
//        $(".support-dropdown select").selectOption("Technical Team");
//        $("support-checkboxes ul li:nth-child(2) input").click();
//
//        $("support-date input").click();
//        $(".flatpickr-day.today ~span").click();//PARA SELECCIONAR UN DIA DESPUES DE TODAY
//        $(".flatpickr-day.nextMonthDay").click();//PARA SELECCIONAR CUALQUIER DIA DEL PROXIMO MES
//        $(".flatpickr-day.prevMonthDay").click();//PARA SELECCIONAR CUALQUIER DIA ANTES DE HOY
//
//        $("button[type=submit]").click();
//        $("div[role=alert]").shouldHave(text("Thanks for contacting us!"));




    }


    @Test
    public void testFormFieldsPom() {

        formTestPage
                .open()
                .assertUrl("https://rahulshettyacademy.com/client/#/auth/login");///podria seguir anidando acciones


        String title = title();
        Assert.assertEquals(title, "Let's Shop");


        formTestPage.registerButton().click();
        SelenideElement element = $("h1");
        System.out.println(element.text());
        $("h1").shouldHave(text("Practice Website for Rahul Shetty Academy Students"));


        formTestPage.firstName().val("Rodolfo");
        formTestPage.lastName().val("Aicardi");
        formTestPage.userEmail().val("rodolfo@gmail.com");
        formTestPage.userMobile().val("3128569547");
        formTestPage.occupation().selectOption("Engineer");
        formTestPage.genre().click();

    }


    @Test
    public void testuploadFiles() {

        open("https://the-internet.herokuapp.com/upload");
        String url = WebDriverRunner.url();


        $("#file-upload").uploadFile(new File("src/test/data/Captura de pantalla 2025-09-04 224315.png"));

        $("#file-submit").click();
        $("h3").shouldHave(text("File Uploaded!"));


        /// ESTE EJMPLO PARA SUBIR ARCHIVOS ESTA EN LA PAGINA QUE NO FUNCIONA ES MEJOR VER EL VIDEO DE NUEVO PORQUE EXPLICA CUANDO SE ´PONE SELECCIONAR
        //ARCHIVO AHI ES DONDE APARECE CARGAR ARCHIVO UN BOTON ADICIONAL ESE PROCEDIMIENTO ES DIFERENTE PERO A NIVEL DE HTML LO QUE PASA
        //ES QUE CUANDO DA EN SELECCIONAR SE REMUEVE UNA CLASE Y ESO HACE QUE APAREZCA EL OTRO BOTON
//        executeJavaScript("document.getElementById(\"upfile_1\").classList.remove(\"file_input_hidden\")");
//        $("#upfile_1").uploadFile(new File("src/test/data/Captura de pantalla 2025-09-04 224315.png"));
//        $("#upload_1").click();
//        $("#wfu_messageblock_header_1_label_1").shouldHave(text("uploaded successfully"));
    }
}
