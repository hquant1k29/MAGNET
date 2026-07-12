public class GPTCloneBench  {

public float solution (float X, float [] A)  {
	
    Set < Float > set = new HashSet < Float > ();
		
    float sum1 = 0, sum2 = 0;
		
    for (float i = 0;
		
    i <= X;
		 i ++)  {
		
        sum1 += i;
			
    
		}
    for (float i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (set.contains (A [i])) continue;
			
        set.add (A [i]);
			
        sum2 += A [i];
			
        if (sum1 == sum2) return i;
			
    
		}
    return - 1;
		

	}


}