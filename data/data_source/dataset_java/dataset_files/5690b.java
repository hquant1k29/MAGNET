public class GPTCloneBench  {

public long solution (long X, long [] A)  {
	
    Set < Long > leaves = new HashSet < > ();
		
    for (long i = 0;
		
    i < A.length;
		 i ++)  {
		
        leaves.add (A [i]);
			
        if (leaves.contains (X) && leaves.size () == X) return i;
			
    
		}
    return - 1;
		

	}


}