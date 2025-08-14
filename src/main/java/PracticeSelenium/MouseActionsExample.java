package PracticeSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class MouseActionsExample {
    WebDriver driver = new ChromeDriver();
    Actions actions = new Actions(driver);

    @Test
    public  void MouseClickAction() throws InterruptedException {

        driver.manage().window().maximize();
        // ======== Example 1: Click, Double Click, Right Click ========
        driver.get("https://demoqa.com/buttons");

        WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));
        WebElement rightClickBtn = driver.findElement(By.id("rightClickBtn"));
        WebElement clickBtn = driver.findElement(By.xpath("//button[text()='Click Me']"));

        // Double Click
        actions.contextClick(doubleClickBtn).perform();
        Thread.sleep(1000);
        //Assertion check
        boolean isDoubleClickSuccess = !driver.findElements(By.id("doubleClickMessage")).isEmpty();
        Assert.assertTrue(isDoubleClickSuccess, "Double Click Not performed");

        // Right Click
        actions.contextClick(rightClickBtn).perform();
        Thread.sleep(1000);

        // Single Click
        actions.click(clickBtn).perform();
        Thread.sleep(1000);
    }

    @Test
    public  void DragDrop() throws InterruptedException {
        // ======== Example 2: Drag and Drop ========
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/droppable");

        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));

        actions.dragAndDrop(source, target).perform();
        Thread.sleep(1000);
    }

    @Test
    public void MouseHover() throws InterruptedException {
        // ======== Example 3: Mouse Hover ========
        driver.get("https://demoqa.com/menu");

        WebElement menuItem = driver.findElement(By.xpath("//a[text()='Main Item 2']"));
        actions.moveToElement(menuItem).perform();
        Thread.sleep(2000); // pause to see the submenu

        driver.quit();
    }

    @Test
    public void DragByOfSet() throws InterruptedException {

        driver.get("https://demoqa.com/slider");
        WebElement sliderHandle = driver.findElement(By.xpath("//input[@type='range']"));
        actions.clickAndHold(sliderHandle).moveByOffset(50, 0).release().perform();
        Thread.sleep(5000);
    }

    @AfterClass
    public void close() {
        driver.quit();
    }

}
