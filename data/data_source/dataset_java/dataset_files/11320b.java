public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> seen = new HashSet<>();
		
    int sum = X*(X+1)/2;
		
    int partialSum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] > X || seen.contains(A[i]))  {
			
            continue;
				
        
			}
        partialSum += A[i];
			
        seen.add(A[i]);
			
        if (sum == partialSum)  {
			
            return i;
				
        
			}
    
		}
    return - 1;
		

	}


}