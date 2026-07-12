public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum1 = IntStream.rangeClosed(0, X).sum();
		  
    int sum2 = 0;
		
    Set<Integer> set = new HashSet< >();
		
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