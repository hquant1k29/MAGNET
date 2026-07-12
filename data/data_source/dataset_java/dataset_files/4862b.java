public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > singular = new HashSet < Integer > ();
		
    int accum = 0, join = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        accum += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (singular.contains (A [i])) continue;
			
        singular.add (A [i]);
			
        join += A [i];
			
        if (accum == join) return i;
			
    
		}
    return -1;
		

	}


}