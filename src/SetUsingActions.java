/**
 * Recommendations and Rules for Custom Actions
 * 1. The parameter data types supported are String and Array.
 * 2. All custom actions must return ActionResponse object only.
 *    a. If action gets passed, set ExecutionResult.PASSED to ActionResponse.
 *    b. If action gets failed, set ExecutionResult.FAILED to ActionResponse.
 *    c. If action has defect, set ExecutionResult.DEFECT to ActionResponse.
 * 3. Action response must have message with it. use setMessage() method of ActionResponse
 * 4. For action specific logging use ApplicationLogger. e.g. applicationLogger.writeToErrorLog(), applicationLogger.writeToInfoLog()
 */

        import com.helpers.ElementFinderUtil;
        import com.qualitia.execution.ActionResponse;
        import com.qualitia.execution.ApplicationLogger;
        import com.qualitia.utilities.NumberUtil;
        import org.openqa.selenium.JavascriptExecutor;
        import org.openqa.selenium.WebElement;
        import com.helpers.QualitiaActionsUtil;
        import com.qualitia.constants.ExecutionResult;
        import com.qualitia.execution.failureclassifications.FailureCategories;
        import com.webdriverfw.Wrappers.WebEdit;
        import com.qualitia.libraries.ObjectInfo;
        import com.qualitia.messages.LoggerMessage;
        import com.qualitia.utilities.StringUtil;
        import org.openqa.selenium.interactions.Actions;

        import java.util.List;

public class SetUsingActions extends WebEdit {

    public ActionResponse setTextUsingActions(ObjectInfo object,String indexOfElement, String value) {

        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();
        actionResponse.setExecutionResult(ExecutionResult.FAILED);

        if(StringUtil.isNullorEmpty(indexOfElement)){
            applicationLogger.writeToInfoLog("Since a valid value for the index parameter is not given, hence assuming the default value as a '1'");
            indexOfElement = "1";
        }else if(NumberUtil.isPostiveInteger(indexOfElement)){
            actionResponse.setMessage("Negative values for 'index' parameter is not allowed. hence assuming the default value as a '1'");
            indexOfElement = "1";
        }

        if (StringUtil.isNullorEmpty(value)) {
            applicationLogger.writeToInfoLog("Since a valid value for the parameter is not given, assuming the default value as a zero length empty string.");
            value = "";
        }

        List<WebElement> webElements = ElementFinderUtil.getWebElementsUsingMultiLocator(getWebDriver(),object, applicationLogger);
        if (webElements.isEmpty()) {
            actionResponse.setMessage("Objets not found", FailureCategories.Category.OBJECT_NOT_FOUND);
            return actionResponse;
        }
        applicationLogger.writeToInfoLog("'"+ webElements.size()+"' elements found for performing set action");

        int index = Integer.parseInt(indexOfElement);
        if(webElements.size()<index){
            actionResponse.setMessage("The value of index '"+ index +"' exceeding the size of elements found i.e. '" + webElements.size(), FailureCategories.Category.INVALID_TEST_DATA);
            return actionResponse;
        }

        WebElement setElement = webElements.get(index-1);
        Actions actions = new Actions(getWebDriver());
        actions.moveToElement(setElement).sendKeys(value).perform();

        actionResponse.setMessage("The value '" + value + "' is set successfully");
        actionResponse.setExecutionResult(ExecutionResult.PASSED);
        return actionResponse;

    }


}
