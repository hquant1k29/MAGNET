public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int[] arr = new int[X+1];
		
    int total = X * (X + 1) / 2;
		
    int currSum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (arr[A[i]] == 0)  {
			 
            arr[A[i]] = A[i];
				
            currSum += A[i];
				 
        
			} 
        if (total == currSum)  {
			 
            return i;
				
        
			}
    
		} 
    return -1;
		

	}


}