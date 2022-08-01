package web;

import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.webdriverfw.Wrappers.General;

public class sumOfArrayElements extends General {

    public ActionResponse SummationOfArrayElements(String arrayInStringFormat, String resultKey) {
        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        String[] arrayElements = arrayInStringFormat.split("\\^");
        double sum = 0.0D;
        byte b = 0;
        for (int i = arrayElements.length; b < i; ) {
            String element = arrayElements[b];
            try {
                sum += Double.parseDouble(element);
            } catch (NumberFormatException numExc) {
                applicationLogger.writeToErrorLog(numExc);
                actionResponse.setExecutionResult(ExecutionResult.FAILED);
                actionResponse.setMessage("Data for variable '" + arrayInStringFormat + "'is not valid. Exception : " + numExc.getMessage(), FailureCategories.Category.ACTION_FAILURE);
                return actionResponse;
            }
            b = (byte) (b + 1);
        }
        if (storeData(resultKey, Double.toString(sum))) {
            actionResponse.setExecutionResult(ExecutionResult.PASSED);
            actionResponse.setMessage("Data '" + sum + "' is stored in variable '" + resultKey + "' successfully.");
        } else {
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            actionResponse.setMessage("Failed to store data '" + sum + "' in key '" + resultKey + "'.");
        }
        return actionResponse;
    }
}
