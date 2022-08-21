package web; /**
* Recommendations and Rules for Custom Actions
* 1. The parameter data types supported are String and Array. 
* 2. All custom actions must return following integer values only.
*    a. If action gets passed, return value should be 0.
*    b. If action gets failed, return value should be 1.
*    c. If action has defect, return value should be 2.
*/

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.qualitia.constants.ExecutionResult;
import com.qualitia.execution.ActionResponse;
import com.qualitia.execution.ApplicationLogger;
import com.qualitia.execution.failureclassifications.FailureCategories;
import com.webdriverfw.Wrappers.General;

public class dateComparison extends General {

	/**
	 * The function tells that first date is after or before or equal to the second date
	 * It uses compareTo method to compare dates
	 * And stores the result in Key provided as parameter
	 *
	 * @param dateFormat The date format in which you want to give dates as parameters
	 * @param firstDate The first date
	 * @param secondDate The second date to compare with
	 * @param resultKey It will store the result of comparison
	 * @return status as Pass if successful else Fail
	 * @throws ParseException
	 */
	public ActionResponse compareDates(String dateFormat, String firstDate, String secondDate, String resultKey) throws ParseException {
		ActionResponse actionResponse = getActionResponse();
		ApplicationLogger applicationLogger = actionResponse.getApplicationLogger();

		String data="";
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat);
		Date date1 = simpleDateFormat.parse(firstDate);
		Date date2 = simpleDateFormat.parse(secondDate);

		//here action compare the dates and stores result
		if (date1.compareTo(date2) > 0) {
			actionResponse.setMessage("First Date is after Second Date.");
			data="First Date is after Second Date";
		} else if (date1.compareTo(date2) < 0) {
			applicationLogger.writeToInfoLog("First Date is before Second Date.");
			 data="First Date is before Second Date";
		} else if (date1.compareTo(date2) == 0) {
			applicationLogger.writeToInfoLog("Both dates are same.");
			data="Both dates are same.";
		}
		//This condition checks if result is store in the key or not
		if (storeData(resultKey, data))
		{
			actionResponse.setMessage("Date Comparison Information '" + data + "' is stored successfully in variable: " + resultKey + ".");
			actionResponse.setExecutionResult(ExecutionResult.PASSED);
		} else {
			actionResponse.setExecutionResult(ExecutionResult.FAILED);
			actionResponse.setMessage("Failed to store Date Comparison Information in key '" + resultKey + "'.", FailureCategories.Category.FAILED_TO_STORE_DATA);
		}
		return actionResponse;
	}
}