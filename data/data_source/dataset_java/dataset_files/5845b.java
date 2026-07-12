public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    List<Integer> seenNums = new ArrayList<Integer>();
		
    for (int iii = 0;
		
    iii < A.length;
		 iii ++)  {
		
        int currentVal = A[iii];
			
        if (currentVal <= searchedValue && ! seenNums.contains (currentVal))  {
			
            sum += currentVal;
				
            if (sum == sumV)  {
				
                return iii;
					
            
				}
            seenNums.add (currentVal);
				
        
			}
    
		}
    return - 1;
		

	}


}