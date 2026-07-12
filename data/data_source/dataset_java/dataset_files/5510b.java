public class GPTCloneBench  {

public int solution (int X, int [] C)  {
	
    Set < Integer > set = new HashSet < Integer > ();
		
    int sum1 = 0;
		
    int sum2 = 0;
		
    for (int i = 0;
		
    i <= X;
		 i++)  {
		
        sum1 += i;
			
    
		}
    for (int i = 0;
		
    i < C.length;
		 i++)  {
		
        sum2 += C [i];
			
        if (set.contains (C [i])) continue;
			
        set.add (C [i]);
			
        if (sum1 == sum2) return i;
			
    
		}
    return - 1;
		

	}


}