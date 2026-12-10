package taller;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.*;
import java.time.Duration;

public class Ejercicio1 {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        Path carpeta = Paths.get("evidencias_consulta");
        try {
            driver.manage().window().maximize();
            Files.createDirectories(carpeta);
            driver.get("https://www.demoblaze.com/");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#tbodyid .card-title a")));
            captura(driver, carpeta.resolve("01_catalogo.png"));
            WebElement anterior = driver.findElement(
                    By.cssSelector("#tbodyid .card-title a"));
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Phones"))).click();
            wait.until(ExpectedConditions.stalenessOf(anterior));
            wait.ignoring(StaleElementReferenceException.class).until(d -> {
                d.findElement(By.linkText("Nokia lumia 1520")).click();
                return true;
            });
            WebElement nombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.name")));
            String producto = nombre.getText();
            if (!producto.equals("Nokia lumia 1520")) {
                throw new IllegalStateException("Producto incorrecto: " + producto);
            }
            System.out.println("Producto consultado: " + producto);
            captura(driver, carpeta.resolve("02_detalle.png"));
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
            try {
                Alert alerta = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.alertIsPresent());
                System.out.println("Alerta: " + alerta.getText());
                alerta.accept();
            } catch (TimeoutException e) {
                System.out.println("No aparecio alerta; se verificara el carrito.");
            }
            wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//tbody[@id='tbodyid']//td[normalize-space()='Nokia lumia 1520']")));
            captura(driver, carpeta.resolve("03_carrito.png"));
            System.out.println("Validacion exitosa: producto presente en el carrito.");
        } finally {
            driver.quit();
        }
    }

    private static void captura(WebDriver driver, Path destino) throws Exception {
        Path origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
        Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Captura guardada: " + destino.toAbsolutePath());
    }
}
