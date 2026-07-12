public class GPTCloneBench  {

  public double getSum ()  {
	
        double result = this.amount;
		
        if (this.subAccounts != null)  {
		
            Iterator<Balance> itr = this.subAccounts.iterator();
			
            while(itr.hasNext())  {
			
                result += itr.next().getSum();
				
            
			}
        
		}
        return result;
		

	}


}