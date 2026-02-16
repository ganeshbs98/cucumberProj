package drivers;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DriverInstance {

    public static ThreadLocal<RemoteWebDriver> driver=new ThreadLocal<>();
    public static WebDriverWait wait;

    public static RemoteWebDriver browser(){
        return driver.get();
    }
    public static void setDriver(RemoteWebDriver driverInstance){
        driver.set(driverInstance);
    }
}
