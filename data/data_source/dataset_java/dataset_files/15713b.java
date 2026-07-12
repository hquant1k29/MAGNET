public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    Set<Integer> requiredLeaves = IntStream.rangeClosed(1, X).boxed().collect(Collectors.toSet());
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        requiredLeaves.remove(A[i]);
			
        if (requiredLeaves.isEmpty()) return i;
			
    
		}
    return -1;
		

	}


}