package web.general;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.webdriverfw.Wrappers.General;

public class RGBtoHex extends General{
    /**
     * This action converts RGB value given as input into the equivalent HEX value
     * @param RGBString - RGB value that is to be converted in HEX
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
            String substringRGB = RGBString.substring(5, RGBString.length() - 1);
            String str1[] = substringRGB.split(", ");

            /*
            The array is then parsed by parts in loop to calculate the equivalent HEX value.
            Final it is combined to calculate a final HEX value.
             */
            String finalHexVAlue = "";
            for (String a : str1) {
                String calculatedHex = calculateHex(a);
                finalHexVAlue = finalHexVAlue + calculatedHex;
            }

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

    /*
    Converts the given colour code into its equivalent hexadecimal number
     */
    private String calculateHex(String a) {
        String strHex = "";
        String arrHex[] = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F" };

        int integerRGB = Integer.parseInt(a);
        int j = integerRGB / 16;
        float f = (float)integerRGB /16;
        float k = (f-(float)j) * 16;
        int m = (int) k;
        strHex = strHex + arrHex[j] + arrHex[m];

        return strHex;
    }
}
