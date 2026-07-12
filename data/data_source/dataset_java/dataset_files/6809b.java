public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	 
        int sum = 0;
		 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        Set < Integer > userSet = new HashSet < Integer > ();
		 
        int res = 0;
		 
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! userSet.contains (A [iii]))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        res = iii;
						 
                        break;
						 
                    
					} 
                    userSet.add (A [iii]);
					 
                
				} 
            
			} 
        
		} 
        return res;
		 

	}


}