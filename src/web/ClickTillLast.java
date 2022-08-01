package web; /**
* Recommendations and Rules for Custom Actions
* 1. The parameter data types supported are String and Array. 
* 2. All custom actions must return following integer values only.
*    a. If action gets passed, return value should be 0.
*    b. If action gets failed, return value should be 1.
*    c. If action has defect, return value should be 2.
*/

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.webdriverfw.Wrappers.General;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ClickTillLast extends General {

	public ActionResponse ClickNTimes(String number, String xpathOfWebElement) throws InterruptedException {
		ActionResponse actionResponse = getActionResponse();
		ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

		try {
			WebDriver driver = getWebDriver();

			int no = Integer.parseInt(number);

			for (int i = 0; i < no; i++) {
				driver.findElement(By.xpath(xpathOfWebElement)).click();
				applicationLogger.writeToInfoLog(String.format("Clicked on %s element.", xpathOfWebElement));
				applicationLogger.writeToInfoLog("clicked " + i + " times");
				//TODO need to wait for page to load after every click
			}
			actionResponse.setExecutionResult(ExecutionResult.PASSED);
			actionResponse.setMessage(String.format("Clicked %s times on %s element successfully.", number, xpathOfWebElement));
		} catch (Exception ex) {
			actionResponse.setMessage("Exception occurred : " + ex.getMessage(), FailureCategories.Category.ACTION_FAILURE);
			applicationLogger.writeToErrorLog(ex);
			actionResponse.setExecutionResult(ExecutionResult.FAILED);
		}
		return actionResponse;
	}
}