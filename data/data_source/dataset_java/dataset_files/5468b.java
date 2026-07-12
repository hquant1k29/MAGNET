public class GPTCloneBench  {

public double getSum ()  {
	
    double result = this.amount;
		
    if (this.subAccounts != null)  {
		
        for (int i = 0;
			 i < this.subAccounts.length;
			 i++)  {
			
            Balance subAccount = this.subAccounts[i];
				
            result = result + subAccount.getSum ();
				
        
			}
    
		}
    return result;
		

	}


}