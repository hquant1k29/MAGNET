public class GPTCloneBench  {

public double getSum()  {
	
    double result = this.amount;
		
    if (this.subAccounts != null) 
        for (Balance subAccount : this.subAccounts)
            result += subAccount.getSum();
		
    return result;
		

	}


}