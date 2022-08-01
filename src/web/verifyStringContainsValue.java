package web;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.qualitia.utilities.StringUtil;
import com.webdriverfw.Wrappers.General;

public class verifyStringContainsValue extends General {

    public ActionResponse VerifyIfStringContainsRegularExpression(String mainString, String subStringInRegExpForm, String caseSensitive, String resultKey) {
        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        if (StringUtil.isNullorEmpty(mainString) || StringUtil.isNullorEmpty(subStringInRegExpForm)) {
            actionResponse.setMessage("One / Both of the strings sent are either Empty, Null or is not a string.Please verify.", FailureCategories.Category.INVALID_TEST_DATA);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }
        if (StringUtil.isNullorEmpty(caseSensitive)) {
            caseSensitive = "true";
            applicationLogger.writeToInfoLog("The CaseSensitive data passed is empty. Hence its set to the default value 'True'");
        } else if (caseSensitive.equalsIgnoreCase("true") || caseSensitive.equalsIgnoreCase("false")) {
            applicationLogger.writeToInfoLog("Case Sensitive Parameter's value is : " + caseSensitive);
        } else {
            applicationLogger.writeToInfoLog("The CaseSensitive data passed '" + caseSensitive + "' is invalid. Hence its set to the default value 'True'");
            caseSensitive = "true";
        }

        Boolean isCaseSensitive = Boolean.valueOf(caseSensitive);
        if (isCaseSensitive) {

            Pattern pattern = Pattern.compile(subStringInRegExpForm);
            Matcher matcher = pattern.matcher(mainString);

            if (matcher.find()) {
                storeData(resultKey, "true");
                applicationLogger.writeToInfoLog("The value 'true' is stored in the key " + resultKey);
                actionResponse.setMessage("The String '" + mainString + "' contains  the substring '" + subStringInRegExpForm + "' with CaseSensitive comparison as : " + caseSensitive);
            } else {
                storeData(resultKey, "false");
                applicationLogger.writeToInfoLog("The value 'false' is stored in the key " + resultKey);
                actionResponse.setMessage("The String '" + mainString + "' does not contains the substring '" + subStringInRegExpForm + "' with CaseSensitive comparison as : " + caseSensitive + ", Please Verify.");
            }
        } else {

            mainString = mainString.toLowerCase();
            subStringInRegExpForm = subStringInRegExpForm.toLowerCase();

            Pattern pattern = Pattern.compile(subStringInRegExpForm);
            Matcher matcher = pattern.matcher(mainString);

            if (matcher.find()) {
                storeData(resultKey, "true");
                applicationLogger.writeToInfoLog("The value 'true' is stored in the key " + resultKey);
                actionResponse.setMessage("The String '" + mainString + "' contains  the substring '" + subStringInRegExpForm + "' with CaseSensitive comparison as : " + caseSensitive);
            } else {
                storeData(resultKey, "false");
                applicationLogger.writeToInfoLog("The value 'false' is stored in the key " + resultKey);
                actionResponse.setMessage("The String '" + mainString + "' does not contains  the substring '" + subStringInRegExpForm + "' with CaseSensitive comparison as : " + caseSensitive + ", Please Verify.");
            }
        }
        actionResponse.setExecutionResult(ExecutionResult.PASSED);
        return actionResponse;
    }

}

