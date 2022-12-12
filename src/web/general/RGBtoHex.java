package web.general;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.webdriverfw.Wrappers.General;

public class RGBtoHex extends General{
    /**
     * This action converts RGB value given as input into the equivalent HEX value
     * @param RGBString - RGB value that is to be converted in HEX. Example input: #RGB(0,255,255)
     * @param keyHexString - key to store HEX value
     * @return
     */
    public ActionResponse ConvertRGBtoHex(String RGBString,String keyHexString) {

        ActionResponse actionResponse = getActionResponse();
        ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();
        actionResponse.setExecutionResult(ExecutionResult.FAILED);
        try {
            /*
            The following code is used to split the RGB input into the three digit notation
            R, G and B and then are stored in an array
             */
            String substringRGB = RGBString.substring(5, RGBString.length() - 1).trim();
            String arrayRGB[] = substringRGB.split(",");

            /*
            The array is then parsed by parts in loop to calculate the equivalent HEX value.
            Final Hex value is calculated
             */
            String finalHexVAlue = String.format("#%02X%02X%02X", Integer.parseInt(arrayRGB[0]), Integer.parseInt(arrayRGB[1]),
                    Integer.parseInt(arrayRGB[2]));

            /*
            The Final output is stored in key.
             */
            storeData(keyHexString, finalHexVAlue.toLowerCase());

            actionResponse.setExecutionResult(ExecutionResult.PASSED);
            actionResponse.setMessage("Action executed successfully converted "+RGBString+" to Hex "+finalHexVAlue);
        } catch (Exception ex) {
            applicationLogger.writeToErrorLog(ex);
            actionResponse.setMessage("Exception occurred : " + ex.getMessage(), FailureCategories.Category.ACTION_FAILURE);
            ex.printStackTrace();
        }
        return actionResponse;
    }

}
