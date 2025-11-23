package Tej_HomeworkOct;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;


public class LoginToLearningMaterial {
    WebDriver driver;

   @BeforeTest
   public void launchBrowser(){
      driver = new EdgeDriver();
   }

   @Test
    public void startBrowser () throws InterruptedException {
        //driver = new ChromeDriver();
        driver.get("https://www.ndosiautomation.co.za/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
   }
   
   @Test(priority = 1)
   public void verifyHomePageIsDisplayed(){
         driver.findElement(By.xpath("//*[@id=\"overview-hero\"]")).isDisplayed();
   }

    @Test(priority = 2)
    public void clickLearningMaterials() throws InterruptedException {
        driver.findElement(By.id("nav-btn-practice")).click();
        Thread.sleep(3000);
    }


    @Test(priority = 3)
    public void enterEmail() {
        driver.findElement(By.id("login-email")).sendKeys("ninja@gmail.com");

    }

    @Test(priority = 4)
    public void enterPassword(){
        driver.findElement(By.id("login-password")).sendKeys("123456789");

    }

    @Test(priority = 5)
    public void clickLoginButton() throws InterruptedException{
        driver.findElement(By.id("login-submit")).click();
        Thread.sleep(3000);

    }


    @Test(priority = 6)
    public void clickWebAutomationBasicForm() throws InterruptedException{
       driver.findElement(By.id("tab-btn-password")).click();
        Thread.sleep(3000);
   }


    @Test(priority = 7)
    public void enterFullName(){
        driver.findElement(By.id("name")).sendKeys("Tejushvini Beesoon");

    }

       @Test(priority = 8)
    public void enterEmailAddress2(){
        driver.findElement(By.id("email")).sendKeys("ninja@gmail.com");

    }

    @Test(priority = 9)
    public void SelectAge(){
        driver.findElement(By.id("age")).sendKeys("20");

    }

    @Test(priority = 10)
    public void SelectGender(){
        driver.findElement(By.xpath("//*[@id=\"gender\"]")).sendKeys("Female");

    }

    @Test(priority = 11)
    public void SelectCountry(){
        driver.findElement(By.xpath("//*[@id=\"country\"]")).sendKeys("Canada");

    }

    @Test(priority = 12)
    public void ExperienceLevel(){
        driver.findElement(By.xpath("//*[@id=\"experience\"]")).sendKeys("Beginner (0-1 years)");

    }

    @Test(priority = 13)
    public void skill(){
        driver.findElement(By.xpath("//*[@id=\"skill-testing\"]")).click();

    }

    @Test(priority = 14)
    public void comments(){
        driver.findElement(By.xpath("//*[@id=\"comments\"]")).sendKeys("Hello");

    }

    @Test(priority = 15)
    public void Terms(){
        driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();

    }

    @Test(priority = 16)
    public void SubmitForm() throws InterruptedException{
        driver.findElement(By.id("submit-btn")).click();
        Thread.sleep(3000);

    }

    @AfterTest
    public void closeBrowser(){
       driver.quit();
    }
}
