public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > single = new HashSet < Integer > ();
		
    int allX = 0, allA = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        allX += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (single.contains (A [i])) continue;
			
        single.add (A [i]);
			
        allA += A [i];
			
        if (allX == allA) return i;
			
    
		}
    return -1;
		

	}


}