public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
        int searchedValue = X;
		 
        int sumV = searchedValue * (searchedValue + 1) / 2;
		 
        int sum = 0;
		 
        List < String > linkedList = new LinkedList < String > ();
		 
        int res = 0;
		 
        for (int iii = 0;
		 iii < A.length;
		 iii ++)  {
		 
            if (A [iii] <= searchedValue)  {
			 
                if (! linkedList.contains (String.valueOf (A [iii])))  {
				 
                    sum += A [iii];
					 
                    if (sum == sumV)  {
					 
                        res = iii;
						 
                        break;
						 
                    
					} 
                    linkedList.add (String.valueOf (A [iii]));
					 
                
				} 
            
			} 
        
		} 
        return res;
		

	}


}