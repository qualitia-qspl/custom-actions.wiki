package web;

import java.util.HashMap;
import java.util.Map;

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.qualitia.platform.PlatformType;
import com.webdriverfw.Wrappers.General;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

public class quitDriver extends General {

    public ActionResponse QuitDriverReInstantiate() {
        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        try {
            switch (getBrowserName().toLowerCase()) {
                case "firefox" -> createWebDriver(PlatformType.FIREFOX);
                case "iexplore" -> createWebDriver(PlatformType.INTERNET_EXPLORER);
                case "googlechrome" -> {
                    DesiredCapabilities capabilities = DesiredCapabilities.chrome();
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--disable-extensions");
                    Map<String, Object> prefs = new HashMap<String, Object>();
                    prefs.put("credentials_enable_service", Boolean.FALSE);
                    prefs.put("profile.password_manager_enabled", Boolean.FALSE);
                    options.setExperimentalOption("prefs", prefs);
                    capabilities.setCapability("goog:chromeOptions", options);
                    createWebDriver(PlatformType.CHROME, capabilities);
                }
                case "safari" -> createWebDriver(PlatformType.SAFARI);
            }
            actionResponse.setMessage("Driver Re-Instantiated");
            actionResponse.setExecutionResult(ExecutionResult.PASSED);
        } catch (Exception e) {
            String errMsg = "Exception while Launching browser";
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            actionResponse.setMessage(errMsg + e.getMessage(), FailureCategories.Category.ACTION_FAILURE);
            applicationLogger.writeToErrorLog(e);
        }

        return actionResponse;
    }
}
