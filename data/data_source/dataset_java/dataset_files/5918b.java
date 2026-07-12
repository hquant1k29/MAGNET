public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Map < Integer, Integer > leaves = new HashMap < > ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        leaves.put (A[i], 1);
			
        if (leaves.containsKey (X) && leaves.size () == X) return i;
			
    
		}
    return - 1;
		

	}


}