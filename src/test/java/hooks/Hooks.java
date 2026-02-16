package hooks;

import drivers.DriverInstance;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Hooks extends DriverInstance {

    @BeforeStep
    public void beforeSteps(Scenario scenario){
        scenario.log("Executing before steps hook");
        System.out.println("This is before steps hook");
    }
    @AfterStep
    public void afterSteps(Scenario scenario){
//        scenario.log("Executing after steps hook");
//        Status status=scenario.getStatus();
//        if(status.name().equalsIgnoreCase("passed")){
//            byte[] screenshot=browser().getScreenshotAs(OutputType.BYTES);
//            scenario.attach(screenshot,"image/png",scenario.getName());
//
//        }
    }



    @Before
    public void beforeScenario(Scenario senario){

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        driver.set(new ChromeDriver(options));
        wait=new WebDriverWait(browser(), Duration.ofSeconds(10));
        browser().get("https://naveenautomationlabs.com/opencart");
        browser().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        System.out.println("getName --"+senario.getName());
        System.out.println("id "+senario.getId());
        System.out.println("uri "+senario.getUri());
        System.out.println("lines "+senario.getLine());
        System.out.println("tag names "+senario.getSourceTagNames().toString());
        System.out.println("class "+senario.getClass());
//        String name=senario.getName();
//        System.out.println("This is before scenario hook: "+name);
    }
    @After
    public void afterScenario(Scenario scenario){
        boolean failedStatus=scenario.isFailed();
        System.out.println("This is after scenario hook"+failedStatus);
//        if(failedStatus){
            byte[] screenshot=browser().getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot,"image/png",scenario.getName());


//        }
        browser().quit();
    }
}
