package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.BasePage;
import utilities.Logs;

public class RegistroPage extends BasePage {

    private final By crearCuenta = By.xpath("//a[@data-link-action='display-register-form']");
    private final By radioBtnGenero= By.xpath("//input[@name='id_gender' and @value='1']");
    private final By inputNombre = By.id("field-firstname");
    private final By inputApellido = By.id("field-lastname");
    private final By inputCorreo = By.id("field-email");
    private final By inputContrasena = By.id("field-password");
    private final By inputFechaNacimiento = By.id("field-birthday");
    private final By checkboxes = By.xpath("//input[@type='checkbox']");
    private final By buttonGuardar = By.xpath("//button[@type='submit']");

    public RegistroPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {

    }
    public void clickCrearCuenta() {
        Logs.info("Haciendo click en Crear Cuenta");
        waitForClickable(crearCuenta);
        find(crearCuenta).click();
    }


    public void completarFormulario(String nombre, String apellido, String email, String contrasena, String fechaNacimiento) {
        Logs.info("Completando el Formulario");

        Logs.info("Dando click en tratamiento Sr o Sra ");
        find(radioBtnGenero).click();

        Logs.info("Escribiendo el nombre del usuario");
        find(inputNombre).sendKeys(nombre);

        Logs.info("Escribiendo el apellido del usuario");
        find(inputApellido).sendKeys(apellido);

        Logs.info("Escribiendo el email del usuario");
        find(inputCorreo).sendKeys(email);

        Logs.info("Escribiendo la contrasena del usuario");
        find(inputContrasena).sendKeys(contrasena);

        Logs.info("Escribiendo la fecha de nacimiento del usuario");
        find(inputFechaNacimiento).sendKeys(fechaNacimiento);

        Logs.info("Haciendo click en terminos y condiciones - Privacidad");
        findAll(checkboxes).forEach(WebElement::click);
    }

    public void clickGuardarRegistro() {
        Logs.info("Haciendo click en el boton de guardar Registro");
        waitForClickable(buttonGuardar);
        find(buttonGuardar).click();


    }




}
