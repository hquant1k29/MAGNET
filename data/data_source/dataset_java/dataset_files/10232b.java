public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sum = IntStream.rangeClosed(1, X).sum();
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        if (set.add(A[i]))  {
			
            sum -= A[i];
				
            if (sum == 0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}