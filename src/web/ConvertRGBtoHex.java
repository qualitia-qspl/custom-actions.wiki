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
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.webdriverfw.Wrappers.General;

public class ConvertRGBtoHex extends General {

    public ActionResponse ConvertRGBtoHex(String rgbString, String hexValueKey) {

        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

        try {
            String rgbValuesString = rgbString.substring(5, rgbString.length() - 1);
            applicationLogger.writeToInfoLog(rgbValuesString);
            String[] rgbValuesArray = rgbValuesString.split(", ");
            applicationLogger.writeToInfoLog("RGB values are  : (" + rgbValuesArray[0] + ", " + rgbValuesArray[1] + ", " + rgbValuesArray[2] + ")");

            StringBuilder hex = new StringBuilder();
            for (String value : rgbValuesArray) {
                hex.append(calculateHex(value));
            }
            hex = new StringBuilder(hex.substring(0, hex.length() - 2));
            applicationLogger.writeToInfoLog("Hex value  : " + hex.toString());
            if (storeData(hexValueKey, hex.toString().toLowerCase())) {
                actionResponse.setExecutionResult(ExecutionResult.PASSED);
                actionResponse.setMessage(String.format("The %s '%s' is stored successfully in the key '%s'.", "hexValue", hex.toString(), hexValueKey));
            } else {
                actionResponse.setExecutionResult(ExecutionResult.FAILED);
                actionResponse.setMessage(String.format("Failed to store the %s '%s' in the key '%s'.", "hexValue", hex.toString(), hexValueKey));
            }
        } catch (Exception ex) {
            applicationLogger.writeToErrorLog(ex);
            actionResponse.setMessage("Exception occurred : " + ex.getMessage(), FailureCategories.Category.ACTION_FAILURE);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
        }
        return actionResponse;
    }

    private String calculateHex(String stringValue) {
        String hexValue = "";
        String arr[] = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};
        int value = Integer.parseInt(stringValue);
        int j = value / 16;
        float f = decimalCalculation(value, j);
        float k = (f - (float) j) * 16;
        int m = (int) k;
        hexValue = hexValue + arr[j] + arr[m];
        return hexValue;
    }

    private float decimalCalculation(int x, int d) {
        float sum = d;
        float k = 0;
        for (int i = 1; i <= 5; i++) {
            x = x - (16 * d);
            if (x == 0)
                break;
            x = x * 10;
            d = x / 16;
            k = (float) d;
            double l = Math.pow(10, i);
            sum = sum + (float) (k / l);
        }
        return sum;
    }
}