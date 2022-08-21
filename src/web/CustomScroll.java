package web;
/**
 * Recommendations and Rules for Custom Actions
 * 1. The parameter data types supported are String and Array.
 * 2. All custom actions must return following integer values only.
 * a. If action gets passed, return value should be 0.
 * b. If action gets failed, return value should be 1.
 * c. If action has defect, return value should be 2.
 */

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.webdriverfw.Wrappers.General;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class CustomScroll extends General {

    /**
     * This action will scroll the webpage according to the given parameter i.e. option
     * The action uses scrollTo method for scrolling to top and bottom and scrollBy for other custom options
     *
     * @param option
     * @return
     */
    public ActionResponse CustomScroll(String option) {
        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        WebDriver driver = getWebDriver();
        if (option == "top") {
            ((JavascriptExecutor) driver)
                    .executeScript("window.scrollTo(0, 0)");
        } else if (option == "bottom") {
            ((JavascriptExecutor) driver)
                    .executeScript("window.scrollTo(0, document.body.scrollHeight)");
        } else {
            ((JavascriptExecutor) driver)
                    .executeScript("window.scrollBy(" + option + ")");
        }

        actionResponse.setExecutionResult(ExecutionResult.PASSED);
        actionResponse.setMessage("Scrolled successfully");
        return actionResponse;
    }
}