public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>(X);
		
    IntStream.rangeClosed(1, X).forEach(set::add);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        set.remove(A[i]);
			
        if (set.isEmpty()) 
            return i;
			
    
		}
    return -1;
		

	}


}