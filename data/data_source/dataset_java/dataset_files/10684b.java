public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int[] counter = new int[X+1];
		
    int sum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (counter[A[i]] == 0)  {
			
            counter[A[i]]++;
				
            sum += A[i];
				
        
			}
        if (sum == (X * (X + 1) / 2)) 
            return i;
			
    
		}
    return -1;
		

	}


}