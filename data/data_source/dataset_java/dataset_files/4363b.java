public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        int sum = 0;
		 
        ArrayDeque < Integer > deque = new ArrayDeque < Integer > ();
		 
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! deque.contains (A [iii]))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        return iii;
						 
                    
					} 
                    deque.push (A [iii]);
					 
                
				} 
            
			} 
        
		} 
        return - 1;
		 

	}


}