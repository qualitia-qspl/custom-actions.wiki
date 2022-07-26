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

        import com.qualitia.execution.ActionResponse;
        import com.qualitia.execution.ApplicationLogger;
        import org.openqa.selenium.JavascriptExecutor;
        import org.openqa.selenium.WebElement;
        import com.helpers.QualitiaActionsUtil;
        import com.qualitia.constants.ExecutionResult;
        import com.qualitia.execution.failureclassifications.FailureCategories;
        import com.webdriverfw.Wrappers.WebEdit;
        import com.qualitia.libraries.ObjectInfo;
        import com.qualitia.messages.LoggerMessage;
        import com.qualitia.utilities.StringUtil;

public class SetUsingJS extends WebEdit {


    public ActionResponse setTextUsingJS(ObjectInfo object,String value) {

        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();
        actionResponse.setExecutionResult(ExecutionResult.FAILED);

        if (StringUtil.isNullorEmpty(value)) {
            applicationLogger.writeToInfoLog("Since a valid value for the parameter is not given, assuming the default value as a zero length empty string.");
            value = "";
        }

        WebElement webElement = exist(object, applicationLogger);
        if (QualitiaActionsUtil.isObjectNull(actionResponse, webElement, String.format(LoggerMessage.ELEMENT_NOT_EXIST, object.getObjectClass()), locatorValueExists()))
            return actionResponse;

        try {
            JavascriptExecutor javascriptExecutor = getJavascriptExecutor();
            QualitiaActionsUtil.scrollToObject(javascriptExecutor, webElement);

            javascriptExecutor.executeScript("arguments[0].value = arguments[1]", webElement, value);

            actionResponse.setMessage("The value '" + value + "' is set successfully");
            actionResponse.setExecutionResult(ExecutionResult.PASSED);
        } catch (Exception ex) {
            applicationLogger.writeToErrorLog("Exception message", ex);
            actionResponse.setMessage("Exception occured",FailureCategories.Category.ACTION_FAILURE);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
        }
        return actionResponse;
    }


}

