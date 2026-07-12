public class GPTCloneBench  {

public double getSum()  {
	
    double result = this.amount;
		
    if (Objects.nonNull(this.subAccounts)) 
        for (Balance subAccount : this.subAccounts)
            result += subAccount.getSum();
		
    return result;
		

	}


}