public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > onlyOne = new HashSet < Integer > ();
		
    int countX = 0, countA = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        countX += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (onlyOne.contains (A [i])) continue;
			
        onlyOne.add (A [i]);
			
        countA += A [i];
			
        if (countX == countA) return i;
			
    
		}
    return -1;
		

	}


}