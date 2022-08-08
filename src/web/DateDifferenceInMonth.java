package web;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.qualitia.utilities.StringUtil;
import com.webdriverfw.Wrappers.General;

public class DateDifferenceInMonth extends General {

    /**
     * This function calculates the month difference in startDate and endDate
     * Stores the result in Key variable provided as parameter
     *
     * @param startDate
     * @param startFormat
     * @param endDate
     * @param endFormat
     * @param key
     * @return
     * @throws ParseException
     */
    public ActionResponse CalculateDateDifferenceInMonth(String startDate, String startFormat, String endDate, String endFormat, String key)
            throws ParseException {
        ActionResponse actionResponse = getActionResponse();

        if (StringUtil.isNullorEmpty(startDate) || StringUtil.isNullorEmpty(endDate)) {
            actionResponse.setMessage("The Start Date '" + startDate + "' or End Date '" + endDate + "' is invalid. Please verify.", FailureCategories.Category.INVALID_TEST_DATA);
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
            return actionResponse;
        }

        Date startDate1 = new SimpleDateFormat(startFormat).parse(startDate);
        Date endDate1 = new SimpleDateFormat(endFormat).parse(endDate);
        Calendar startCalendar = new GregorianCalendar();
        startCalendar.setTime(startDate1);
        Calendar endCalendar = new GregorianCalendar();
        endCalendar.setTime(endDate1);

        int diffYear = endCalendar.get(1) - startCalendar.get(1);
        int diffMonth = diffYear * 12 + endCalendar.get(2) - startCalendar.get(2);
        String result = Integer.toString(diffMonth);

        //This condition checks if result is store in the key or not
        if (storeData(key, result)) {
            actionResponse.setMessage("The Difference in Month is '" + result + "' and it is stored in " + key + ".");
            actionResponse.setExecutionResult(ExecutionResult.PASSED);
        } else {
            actionResponse.setMessage("Failed to store Difference in Month in " + key + ".");
            actionResponse.setExecutionResult(ExecutionResult.FAILED);
        }

        return actionResponse;
    }
}
