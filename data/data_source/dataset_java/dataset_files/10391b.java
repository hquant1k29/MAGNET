public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int targetSum = ((X+1)*X)/2;
		
    Set <Integer> set = new HashSet<>();
		
    int currentSum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!set.contains(A[i]))  {
			
            currentSum += A[i];
				
            set.add(A[i]);
				
        
			}
        if (currentSum == targetSum) return i;
			
    
		}
    return -1;
		

	}


}