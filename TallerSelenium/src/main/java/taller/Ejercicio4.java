package taller;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio4 {
    public static void main(String[] args) throws Exception {
        Path carpeta = Paths.get("registros");
        Files.createDirectories(carpeta);
        Path archivo = carpeta.resolve("prueba_busqueda.log");
        WebDriver driver = null;
        try (BufferedWriter log = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            registrar(log, "Inicio de prueba");
            try {
                driver = new ChromeDriver();
                driver.manage().window().maximize();
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
                driver.get("https://automationexercise.com/products");
                WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
                registrar(log, "Página de productos abierta");
                campo.clear();
                campo.sendKeys("jean");
                registrar(log, "Termino buscado: jean");
                wait.until(ExpectedConditions.elementToBeClickable(By.id("submit_search"))).click();
                registrar(log, "Boton Search presionado");
                By titulo = By.xpath("//h2[contains(@class,'title') and translate(normalize-space(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='searched products']");
                wait.until(ExpectedConditions.visibilityOfElementLocated(titulo));
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".features_items .product-image-wrapper")));
                registrar(log, "Resultados encontrados. Validacion exitosa.");
            } catch (Exception e) {
                registrar(log, "Validacion fallida: " + e.getClass().getSimpleName() + " - " + e.getMessage());
                throw e;
            } finally {
                registrar(log, "Fin de prueba");
            }
        } finally {
            try {
                if (driver != null) driver.quit();
            } finally {
                System.out.println("Archivo LOG: " + archivo.toAbsolutePath());
            }
        }
    }

    private static void registrar(BufferedWriter log, String mensaje) throws IOException {
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String linea = fecha + " | " + mensaje;
        log.write(linea);
        log.newLine();
        log.flush();
        System.out.println(linea);
    }
}
