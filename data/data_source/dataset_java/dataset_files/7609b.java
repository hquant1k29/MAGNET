public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    Set<Integer> set = new LinkedHashSet<>();
		  
    int sum1 = X * (X + 1)/ 2;
		  
    int sum2 = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set.contains (A[i])) continue;
			
        sum2 += A[i];
			   
        set.add (A[i]);
			  
        if (sum1 == sum2) return i;
			
    
		}
    return - 1;
		

	}


}