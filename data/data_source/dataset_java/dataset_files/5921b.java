public class GPTCloneBench  {

public double getSum ()  {
	
    double result = 0;
		
    result = result + this.amount;
		
    if (this.subAccounts != null)  {
		
        for (Balance subAccount : this.subAccounts)  {
			
            result = result + subAccount.getSum ();
				
        
			}
    
		}
    return result;
		

	}


}