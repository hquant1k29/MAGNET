public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    Set<Integer> seenNums = new HashSet<Integer>();
		
    for (int iii = 0;
		
    iii < A.length;
		 iii ++)  {
		
        if (A[iii] <= searchedValue && ! seenNums.contains (A[iii]))  {
			
            sum += A[iii];
				
            if (sum == sumV)  {
				
                return iii;
					
            
				}
            seenNums.add (A[iii]);
				
        
			}
    
		}
    return - 1;
		

	}


}