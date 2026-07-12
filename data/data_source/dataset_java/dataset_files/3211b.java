public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    Map<Integer, Boolean> map = new HashMap<>();
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= searchedValue && !map.containsKey(A[i]))  {
			
            sum += A[i];
				
            map.put(A[i], true);
				
            if (sum == sumV)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}