public class GPTCloneBench  {

public double getSum()  {
	
    double result = this.amount;
		
    if (this.subAccounts != null) 
        for (int i = 0;
		 i < subAccounts.size();
		 i++)
            result += subAccounts.get(i).getSum();
		
    return result;
		

	}


}