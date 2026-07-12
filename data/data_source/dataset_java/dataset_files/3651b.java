public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    Set < Integer > individual = new HashSet < Integer > ();
		
    int sumX = 0, sumA = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        sumX += i;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (individual.contains (A [i])) continue;
			
        individual.add (A [i]);
			
        sumA += A [i];
			
        if (sumX == sumA) return i;
			
    
		}
    return -1;
		

	}


}