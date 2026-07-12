public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int len = A.length;
		
    Set < Integer > set = new HashSet < Integer > ();
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        sum1 += (X+i);
			
    
		}
    for (int i = 0;
		 i < len;
		 i ++)  {
		
        if (set.contains (A [i])) continue;
			
        set.add (A [i]);
			
        sum2 += A [i];
			
        if (sum1 == sum2) return i;
			
    
		}
    return - 1;
		

	}


}