package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Header;

public class HeaderSteps {

    private final Header header;

    public HeaderSteps(World world) {
        header = new Header(world.driver);

    }

    @When("Doy click en la opción iniciar sesión")
    public void hacerClickIniciarSesion() {
        header.clickInicioSesion();
    }

    @Then("Debería visualizar mi usuario logeado en la pantalla")
    public void verificarUsuarioLogeado() {
        header.verifyPage();
    }
}
