public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        int sum = 0;
		 
        Map <Integer, Boolean > hashMap = new HashMap < Integer, Boolean > ();
		 
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! hashMap.containsKey (A [iii]))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        return iii;
						 
                    
					} 
                    hashMap.put (A [iii], true);
					 
                
				} 
            
			} 
        
		} 
        return - 1;
		 

	}


}