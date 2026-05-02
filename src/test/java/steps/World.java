package steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.Logs;

import java.time.Duration;

public class World {
    private final String mainUrl = "https://qalab.bensg.com/store";
    WebDriver driver;

    @BeforeAll
    public static void beforeAll() {
        Logs.info("before all");
    }

    @AfterAll
    public static void afterAll() {
        Logs.info("after all");
    }

    @Before
    public void setUp() {
        Logs.debug("Inicializando el driver");
        driver = new ChromeDriver();
        //driver = new FireFoxDrive();
        // driver = new SafariDriver();
        // driver = nwe EdgeDriver();

        Logs.debug("Maximizando la pantalla");
        driver.manage().window().maximize();

        Logs.debug("Eliminando las cookies");
        driver.manage().deleteAllCookies();

        Logs.debug("Agregando implicit Wait");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

       //driver.manage().window().getSize(new Dimension(500,500));

    }

    @After
    public void tearDown() {
        try {
            Thread.sleep(3000);
        }catch (InterruptedException interruptedException){

        }

        Logs.debug("Finalizando el driver");
        if(driver != null){
            driver.quit();
        }
    }

    @Given("Navego a la pagina Store y estoy en la página de la tienda")
    public void navegarPaginaStore() {
        Logs.info("Navegando a la pagina Store");
        driver.get(mainUrl);
    }
}
