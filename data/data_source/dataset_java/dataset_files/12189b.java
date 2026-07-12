public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum1 = IntStream.rangeClosed(0, X).sum();
		
    Set<Integer> set = new HashSet<>();
		
    int sum2 = 0;
		
    for (int i = 0;
		 i < A.length && sum2 < sum1;
		 i++)  {
		
        if (set.add(A[i])) sum2 += A[i];
			
        if (sum2 == sum1) return i;
			
    
		}
    return -1;
		

	}


}