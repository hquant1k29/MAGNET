public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > distinc = new HashSet < Integer > ();
		
    int addCol = 0, cumulat = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        addCol += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (distinc.contains (A [i])) continue;
			
        distinc.add (A [i]);
			
        cumulat += A [i];
			
        if (addCol == cumulat) return i;
			
    
		}
    return -1;
		

	}


}