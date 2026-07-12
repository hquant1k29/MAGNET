public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int targetSum = X*(X+1)/2;
		
    int currentSum = 0;
		
    int[] filled = new int[X+1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (filled[A[i]]==0)  {
			
            filled[A[i]]++;
				
            currentSum += A[i];
				
            if (currentSum == targetSum) return i;
				
        
			} 
    
		}
    return -1;
		

	}


}