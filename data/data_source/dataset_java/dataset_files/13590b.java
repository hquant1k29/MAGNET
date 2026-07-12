public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int acc = X * (X + 1) / 2;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!set.contains(A[i]))  {
			
            set.add(A[i]);
				
            acc -= A[i];
				
        
			}
        if (acc == 0)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}