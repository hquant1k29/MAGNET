public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > uniq = new HashSet < Integer > ();
		
    int totalX = 0, totalA = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        totalX += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (uniq.contains (A [i])) continue;
			
        uniq.add (A [i]);
			
        totalA += A [i];
			
        if (totalX == totalA) return i;
			
    
		}
    return -1;
		

	}


}