public class GPTCloneBench  {

public static int solution(int X, int[] A)  {
	
    Set<Integer> steps = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            steps.add(A[i]);
				
        
			}
        if (steps.size() == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}