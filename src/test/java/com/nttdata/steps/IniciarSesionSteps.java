package com.nttdata.steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class IniciarSesionSteps {

    private WebDriver driver;

    //constructor
    public IniciarSesionSteps(WebDriver driver){
        this.driver = driver;
    }

    /**
     * Escribir el usuario
     * @param usuario del usuario
     */
    public void typeUser(String usuario){
        WebElement cajaEmail = driver.findElement( By.id("field-email") );
        cajaEmail.sendKeys(usuario);
    }

    /**
     * Escribir el password
     * @param clave password del usuario
     */
    public void typePassword(String clave){
        this.driver.findElement(By.id("field-password")).sendKeys(clave);
    }

    /**
     * Hacer click en el botón login
     */
    public boolean login(){
        this.driver.findElement(By.id("submit-login")).click();
        return true;
    }

}
