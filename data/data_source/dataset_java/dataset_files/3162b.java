public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set < Integer > set = new HashSet < Integer > ();
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (set.contains (A [i])) continue;
			
        set.add (A [i]);
			
        sum2 += A [i];
			
        if (sum1 == sum2) return i;
			        if (A[i] <= X)  {
			
            sum1 += A[i];
				
        
			}
    
		}
    return - 1;
		

	}


}