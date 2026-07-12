public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sum1 = (X * (X + 1))/2;
		
    int sum2 = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (set.contains(A[i])) continue;
			
        set.add(A[i]);
			
        sum2 += A[i];
			
        if(sum2 == sum1)
            return i;
			
    
		}
    return -1;
		

	}


}