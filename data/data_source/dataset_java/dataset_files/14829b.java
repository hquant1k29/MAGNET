public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    HashSet<Integer> set = new HashSet<>();
		
    int jumps = 0;
		
    if (X > A.length)  {
		
        return -1;
			
    
		}
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && !set.contains(A[i]))  {
			
            jumps++;
				
            set.add(A[i]);
				
        
			}
        if (jumps == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}