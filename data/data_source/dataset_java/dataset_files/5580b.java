public class GPTCloneBench  {

public double getSum ()  {
	
    double result = this.amount;
		
    if (this.subAccounts != null)  {
		
        Iterator<Balance> i = this.subAccounts.iterator();
			
        while (i.hasNext())
         {
			
            Balance subAccount = i.next();
				
            result = result + subAccount.getSum ();
				
        
			}
    
		}
    return result;
		

	}


}