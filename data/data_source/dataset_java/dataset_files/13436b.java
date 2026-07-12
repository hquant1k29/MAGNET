public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum1 = IntStream.range(0, X + 1).sum();
		
    Set<Integer> set = new ConcurrentSkipListSet<>();
		
    int sum2 = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set.add(A[i]))  {
			
            sum2 += A[i];
				
            if (sum1 == sum2) return i;
				
        
			}
    
		}
    return -1;
		

	}


}