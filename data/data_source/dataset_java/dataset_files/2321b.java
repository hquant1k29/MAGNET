public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > unique = new HashSet < Integer > ();
		
    int left = 0, right = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        left += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (unique.contains (A [i])) continue;
			
        unique.add (A [i]);
			
        right += A [i];
			
        if (left == right) return i;
			
    
		}
    return -1;
		

	}


}