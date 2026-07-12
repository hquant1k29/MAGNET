public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		    BitSet bitSet = new BitSet(searchedValue);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= searchedValue && !bitSet.get(A[i] - 1))  {
			
            sum += A[i];
				
            bitSet.set(A[i] - 1);
				
            if (sum == sumV)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}