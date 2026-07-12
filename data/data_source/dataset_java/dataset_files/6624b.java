public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        int sum = 0;
		 
        Set < Integer > treeSet = new TreeSet < Integer > ();
		 
        int res = 0;
		 
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! treeSet.contains (A [iii]))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        res = iii;
						 
                        break;
						 
                    
					} 
                    treeSet.add (A [iii]);
					 
                
				} 
            
			} 
        
		} 
        return res;
		 

	}


}