package web;

import java.util.List;

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.webdriverfw.Wrappers.General;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CountWebElements extends General {

    /**
     * This action will count the no. of web elements on page with same xpath which is passed as parameter
     * The action uses findElements method to find elements and store them list
     *
     * @param elementXpath
     * @param countKey
     * @return
     */
    public ActionResponse WebElementCountUsingXpath(String elementXpath, String countKey) {
        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        applicationLogger.writeToInfoLog("Entered method to find no of tags added");
        WebDriver driver = getWebDriver();
        List<WebElement> hashtags = driver.findElements(By.xpath(elementXpath));
        for (WebElement ele : hashtags) {
            applicationLogger.writeToInfoLog(ele.getText());
        }

        String elementCount = Integer.toString(hashtags.size());

		//This condition checks if result is store in the key or not
        if (storeData(countKey, Integer.toString(hashtags.size()))) {
            actionResponse.setMessage("Web elements count '" + elementCount + "' is stored successfully in key: " + countKey + ".");
            actionResponse.setExecutionResult(ExecutionResult.PASSED);
        } else {
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            actionResponse.setMessage("Failed to store count in key '" + countKey + "'.", FailureCategories.Category.FAILED_TO_STORE_DATA);
        }

        return actionResponse;
    }
}