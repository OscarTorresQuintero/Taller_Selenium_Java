package taller;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.*;
import java.time.Duration;

public class Ejercicio2 {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            driver.manage().window().maximize();
            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items")));
            WebElement tarjeta = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".features_items .product-image-wrapper")));
            Path carpeta = Paths.get("capturas_componentes");
            Files.createDirectories(carpeta);
            Path imagenTarjeta = carpeta.resolve("tarjeta_producto.png");
            Path imagenCampo = carpeta.resolve("campo_busqueda.png");
            Files.copy(tarjeta.getScreenshotAs(OutputType.FILE).toPath(), imagenTarjeta,
                    StandardCopyOption.REPLACE_EXISTING);
            WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            Files.copy(campo.getScreenshotAs(OutputType.FILE).toPath(), imagenCampo,
                    StandardCopyOption.REPLACE_EXISTING);
            if (!Files.isRegularFile(imagenTarjeta) || !Files.isRegularFile(imagenCampo)
                    || Files.size(imagenTarjeta) == 0 || Files.size(imagenCampo) == 0) {
                throw new IllegalStateException("No se generaron las dos capturas correctamente.");
            }
            System.out.println("Captura de tarjeta: " + imagenTarjeta.toAbsolutePath());
            System.out.println("Captura de campo: " + imagenCampo.toAbsolutePath());
            System.out.println("Validacion exitosa: existen ambas imagenes PNG.");
        } finally {
            driver.quit();
        }
    }
}
