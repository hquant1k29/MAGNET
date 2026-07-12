public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    Set<Integer> tracking = new HashSet<>();
		
    int steps = X;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && tracking.add(A[i])) steps--;
			
        if (steps == 0) return i;
			
    
		}
    return -1;
		

	}


}