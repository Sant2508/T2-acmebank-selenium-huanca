package pe.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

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
}