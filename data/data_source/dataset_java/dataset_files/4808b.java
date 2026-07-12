public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > special = new HashSet < Integer > ();
		
    int sums = 0, sumA = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        sums += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (special.contains (A [i])) continue;
			
        special.add (A [i]);
			
        sumA += A [i];
			
        if (sums == sumA) return i;
			
    
		}
    return -1;
		

	}


}