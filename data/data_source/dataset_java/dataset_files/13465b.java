public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = IntStream.rangeClosed(1, X).boxed().collect(Collectors.toSet());
		
    int sum = (X * (X + 1)) / 2;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        set.remove(A[i]);
			
        if (set.isEmpty()) return i;
			
    
		}
    return -1;
		

	}


}