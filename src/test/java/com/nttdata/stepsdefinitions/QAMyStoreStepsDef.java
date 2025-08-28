package com.nttdata.stepsdefinitions;

import com.nttdata.steps.IniciarSesionSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.Set;
import java.util.Iterator;

import static com.nttdata.core.DriverManagerTienda.getDriver;

public class QAMyStoreStepsDef {
    private WebDriver driver;

    @Dado("que estoy en la pagina de la tienda")
    public void queEstoyEnLaPaginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store/pe/");
        driver.manage().window().maximize();
        //screenShot();
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        IniciarSesionSteps iniciarSesionSteps;
        driver.findElement(By.partialLinkText("Iniciar")).click();
        iniciarSesionSteps = new IniciarSesionSteps(driver);
        iniciarSesionSteps.typeUser(usuario);
        iniciarSesionSteps.typePassword(clave);
        //screenShot();
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String dato1, String dato2) {
        WebDriverWait wait=new WebDriverWait(driver, java.time.Duration.ofMillis(10000));
        System.out.println("pausa");
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"_desktop_cart\"]/div/div/span[1]")));
        System.out.println("este es " +element.getText());
        driver.findElement(By.linkText(dato1)).click();
        driver.findElement(By.linkText(dato2)).click();
    }

    @Y("agrego {string} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(String cantidad) {
        List<WebElement> productos = driver.findElements( By.id("js-product-list"));
        System.out.println("hay " + productos.size());
        WebElement producto = productos.get(0);
        System.out.println("producto=" + producto.getText());
        WebElement foto = producto.findElement(By.tagName("a"));
        foto.click();

        // Abre el popup del producto
        WebElement spanFoto = driver.findElement(By.xpath("//*[@id=\"main\"]/div[1]/div[2]/div[1]/div[2]/div/span[1]"));
        String precio = spanFoto.getAttribute("content");
        String sCantidad = "";
        sCantidad = cantidad + "";
        CharSequence csCantidad = cantidad;
        System.out.println("precio=["+precio+"], cantidad=["+cantidad+"], sCantidad=["+sCantidad+"]");
        //driver.findElement( By.id("quantity_wanted")).sendKeys(sCantidad);

        //double total = Double.parseDouble(precio) * cantidad;
        WebElement boton = driver.findElement(By.xpath("//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[2]/button"));
        System.out.println("boton" + boton.getText());
        boton.click();
    }

    @Entonces("valido en el popup de la confirmacion del productos agregado")
    public void validoEnElPopupDeLaConfirmacionDelProductosAgregado() {
        String ventanaPrincipal = driver.getWindowHandle(); // Guarda el ID de la ventana principal
        System.out.println("ventanaPrincipal="+ventanaPrincipal);
        String ventanaActual = null;
        Set<String> ventanas = driver.getWindowHandles();
        Iterator<String> iterator = ventanas.iterator();
        while (iterator.hasNext()){
            ventanaActual = iterator.next();
            System.out.println("ventanaActual="+ ventanaActual);
        }

        WebDriver driver2 = driver.switchTo().window(ventanaActual);
        WebElement v2 = driver2.findElement(By.id("product"));
        WebElement popup1 = driver2.findElement(By.className("modal-header"));
        System.out.println("popup1=" + popup1.getText());
        List<WebElement> hijos = driver2.findElements(By.className("modal-title"));
        //WebElement hijo3 = popup1.findElement(By.cssSelector("h4[class='modal-title h6 text-sm-center']"));
        //System.out.println("hijo3=" + hijo3.getText());
    }

    @Y("esperar y cerrar")
    public void esperarYCerrar() {
        try{
            System.out.println( "esperar" );
            WebDriverWait wait=new WebDriverWait(driver, java.time.Duration.ofMillis(10000));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/div/a")));
        } catch ( Exception e ){
            System.out.println( "cerrar" );
        }
    }
}
