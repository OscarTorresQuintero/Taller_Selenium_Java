package taller;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio3 {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid .card-title a")));
            Path carpeta = Paths.get("evidencias_fecha");
            Files.createDirectories(carpeta);
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
            String fecha = LocalDateTime.now().format(formato);
            Path inicio = carpeta.resolve("inicio_" + fecha + ".png");
            Path detalle = carpeta.resolve("detalle_" + fecha + ".png");
            if (Files.exists(inicio) || Files.exists(detalle)) {
                throw new IllegalStateException("Ya existe una evidencia de este segundo. Ejecuta nuevamente.");
            }
            captura(driver, inicio);
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#tbodyid .card-title a"))).click();
            WebElement producto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.name")));
            System.out.println("Producto: " + producto.getText());
            captura(driver, detalle);
            System.out.println("Fecha y hora de ejecucion: " + fecha);
            System.out.println("Validacion exitosa: dos capturas con el mismo identificador.");
        } finally {
            driver.quit();
        }
    }

    private static void captura(WebDriver driver, Path destino) throws Exception {
        Files.copy(((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(), destino);
        System.out.println("Captura guardada: " + destino.toAbsolutePath());
    }
}
