public class GPTCloneBench  {

public double getSum()  {
	
    double result = this.amount;
		
    if (this.subAccounts != null) 
        this.subAccounts.forEach(subAccount -> result += subAccount.getSum());
		
    return result;
		

	}


}