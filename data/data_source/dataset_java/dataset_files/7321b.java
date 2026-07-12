public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	 
        int sum = 0;
		 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        Set < Long > hashSet = new HashSet < Long > ();
		 
        int res = 0;
		 
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! hashSet.contains (A [iii]))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        res = iii;
						 
                        break;
						 
                    
					} 
                    hashSet.add ((long) A [iii]);
					 
                
				} 
            
			} 
        
		} 
        return res;
		 

	}


}