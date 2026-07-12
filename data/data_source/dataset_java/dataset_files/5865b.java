public class GPTCloneBench  {

public double getSum ()  {
	
    double result = 0;
		
    if (this.subAccounts != null)  {
		
        for (Balance subAccount : this.subAccounts)  {
			
            result = result + subAccount.getSum ();
				
        
			}
    
		}
    result = result + this.amount;
		
    return result;
		

	}


}