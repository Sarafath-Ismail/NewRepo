package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {
	

	int count=0;
	int trylimit=2;
	
	public boolean retry(ITestResult result) {
		
		
		if(count<trylimit) {
			
			count++;
			return true;
			
		}
		else {
			return false;
		}
	}


}
