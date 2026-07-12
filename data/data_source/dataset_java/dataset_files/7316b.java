public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> set = new TreeSet<>();
		 
    int sum1 = 0, sum2 = 0;
		
    for (int i = X;
		 i >= 0;
		 i--)  {
		
        sum1 += i;
			
    
		}
    for (int i = A.length - 1;
		 i >= 0;
		 i--)  {
		
        if (set.contains (A[i])) continue;
			
        set.add (A[i]);
			
        sum2 += A[i];
			
        if (sum1 == sum2) return i;
			
    
		}
    return - 1;
		

	}


}