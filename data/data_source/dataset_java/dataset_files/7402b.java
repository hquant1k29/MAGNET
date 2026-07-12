public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set < Integer > set = new HashSet<>();
		
    int total = 0, currentSum = 0;
		
    total = IntStream.rangeClosed(0,X).sum();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!set.contains(A[i]))  {
			
            currentSum += A[i];
				
            set.add(A[i]);
				
        
			}
        if (currentSum == total) return i;
			
    
		}
    return -1;
		

	}


}