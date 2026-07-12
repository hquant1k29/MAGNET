public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        int sum = 0;
		 
        List < Integer > vector = new Vector < Integer > ();
		 
        int res = 0;
		 
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! vector.contains (A [iii]))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        res = iii;
						 
                        break;
						 
                    
					} 
                    vector.add (A [iii]);
					 
                
				} 
            
			} 
        
		} 
        return res;
		

	}


}