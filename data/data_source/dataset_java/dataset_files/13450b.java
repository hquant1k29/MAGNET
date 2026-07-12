public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    int n = A.length;
		 
    int arraySum = (X * (X + 1)) / 2;
		
    int currentSum= 0;
		 
    int[] check = new int[X + 1];
		 
    for (int i = 0;
		 i < n;
		 i++)  {
		 
        if (A[i] <= X)  {
			 
            if(check[A[i]]==0) {
				 
                check[A[i]]++;
					 
                currentSum += A[i];
					 
            
				} 
        
			} 
        if (arraySum == currentSum)  {
			 
            return i;
				 
        
			} 
    
		} 
    return -1;
		

	}


}