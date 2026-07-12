public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set < Integer > set = new HashSet < Integer > ();
		
    int cumSum1 = 0, cumSum2 = 0;
		
    for (int i = 0;
		
    i < X;
		 i ++)  {
		
        cumSum1 += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (set.contains (A [i])) continue;
			
        set.add (A [i]);
			
        cumSum2 += A [i];
			
        if (cumSum1 == cumSum2) return i;
			
    
		}
    return - 1;
		

	}


}