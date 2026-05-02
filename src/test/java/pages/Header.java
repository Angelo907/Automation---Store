package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class Header extends BasePage {
    private final By inicioSesion = By.xpath("//span[text()='Iniciar sesión']");
    private final By usuarioLogeado = By.xpath("//a//span[@class='hidden-sm-down']");

    public Header(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {
        Logs.info("Validando usuario logeado");
        waitForVisibility(usuarioLogeado);
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(usuarioLogeado).isDisplayed()),
                () -> Assertions.assertTrue(find(usuarioLogeado).isEnabled())
        );

    }

    public void clickInicioSesion(){
        Logs.info("Haciendo click en inicio sesion");
        find(inicioSesion).click();

    }
}
