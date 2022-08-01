package web;

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.qualitia.utilities.StringUtil;
import com.webdriverfw.Wrappers.General;

public class stringOperation extends General {

    public ActionResponse removeAllTypesOfSpacesWithNormalSpaceAndVerifyStringContainsValue(String mainString, String subString, String caseSensitive) {
        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        applicationLogger.writeToInfoLog("Main String is : " + mainString);
        applicationLogger.writeToInfoLog("Sub String is : " + subString);

        if (StringUtil.isNullorEmpty(mainString) || StringUtil.isNullorEmpty(subString)) {
            actionResponse.setMessage("One / Both of the strings send are either Empty, Null or is not a string.Please verify.", FailureCategories.Category.INVALID_TEST_DATA);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }
//        String mainStringTemp = "";
//        char[] arrayOfChar = null;
//        byte b = 0;
//        for (int i = mainString.toCharArray().length; b < i; ) {
//            char c = arrayOfChar[b];
//            if (c == '?' || c == ' ') {
//                c = ' ';
//            }
//            mainStringTemp = String.valueOf(String.valueOf(mainStringTemp)) + c; b = (byte)(b + 1); }
//
//        mainString = mainStringTemp;

        mainString = mainString.replaceAll("[\\s?]+", " ");
        subString = subString.replaceAll("[\\s?]+", " ");

        applicationLogger.writeToInfoLog("MainString after removing all type of space's with normal space : " + mainString);


        Boolean isCaseSensitive = Boolean.valueOf(caseSensitive);
        if (isCaseSensitive) {

            Boolean res = mainString.contains(subString);
            if (res) {
                actionResponse.setMessage("The mainString " + mainString + " contains the substring " + subString + " with CaseSensitive comparison as : " + caseSensitive);
                actionResponse.setExecutionResult(ExecutionResult.PASSED);
                return actionResponse;
            }
            actionResponse.setMessage("The mainString " + mainString + " does not contain the substring " + subString + " with CaseSensitive comparison as : " + caseSensitive + ".Please verify the values.", FailureCategories.Category.UNEXPECTED_RESULT);
            actionResponse.setExecutionResult(ExecutionResult.DEFECT);
            return actionResponse;
        }
        mainString = mainString.toLowerCase();
        subString = subString.toLowerCase();
        Boolean res = mainString.contains(subString);
        if (res) {
            actionResponse.setMessage("The mainString " + mainString + " contains the substring " + subString + " with CaseSensitive comparison as : " + caseSensitive);
            actionResponse.setExecutionResult(ExecutionResult.PASSED);
            return actionResponse;
        }
        actionResponse.setMessage("The mainString " + mainString + " does not contain the substring " + subString + " with CaseSensitive comparison as : " + caseSensitive + ".Please verify the values.", FailureCategories.Category.UNEXPECTED_RESULT);
        actionResponse.setExecutionResult(ExecutionResult.DEFECT);
        return actionResponse;
    }

}
