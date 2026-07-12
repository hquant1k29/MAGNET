public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int sumV = X * (X + 1) / 2;
		
    int sum = 0;
		
    int[] tempArray = new int[X + 1];
		
     
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (A[i] <= X && tempArray[A[i]] == 0)  {
			
            sum += A[i];
				
            tempArray[A[i]] = 1;
				
            if (sum == sumV)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}