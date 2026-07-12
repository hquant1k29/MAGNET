public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int targetSum = X * (X + 1) / 2;
		
    int currentSum = 0;
		
    HashSet < Integer > found_numbers = new HashSet < Integer >();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            if (found_numbers.add(A[i]))  {
				
                currentSum += A[i];
					
            
				}
            if (currentSum == targetSum)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}