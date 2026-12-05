package pe.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AcmeBankLoginTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String url = Paths.get("src/test/resources/login_acmebank.html")
                .toAbsolutePath()
                .toUri()
                .toString();
        driver.get(url);
    }

    @Test
    @DisplayName("A) Configuración del WebDriver y navegación a login_acmebank.html")
    void testConfiguracionWebDriver() {
        assertTrue(driver.getCurrentUrl().contains("login_acmebank.html"));
    }

    @Test
    @DisplayName("Escenario 1: Login exitoso")
    void testEscenario1LoginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Bienvenido, admin", mensaje);
    }
    @Test
    @DisplayName("Escenario 2: Credenciales inválidas")
    void testEscenario2CredencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("Luis");
        driver.findElement(By.id("password")).sendKeys("00000");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Credenciales inválidas", mensaje);
    }
    @Test
    @DisplayName("Escenario 3: Campos vacíos")
    void testEscenario3CamposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Todos los campos son obligatorios", mensaje);
    }
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}