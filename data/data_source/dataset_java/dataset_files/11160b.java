public class GPTCloneBench  {

public double getSum()  {
	
    double result = amount;
		
    if (subAccounts != null) 
        for (Balance subAccount : subAccounts) 
            result += subAccount.getSum();
		
    return result;
		

	}


}