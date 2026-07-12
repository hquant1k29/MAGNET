public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        int sum = 0;
		 
         ArrayList<Integer> arrayList = new ArrayList<Integer>();
		
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! arrayList.contains (A [iii]))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        return iii;
						 
                    
					} 
                    arrayList.add (A [iii]);
					 
                
				} 
            
			} 
        
		} 
        return - 1;
		 

	}


}