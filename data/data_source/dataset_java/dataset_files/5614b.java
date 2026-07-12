public class GPTCloneBench  {

public float solution (float X, float [] A)  {
	
    Set < Float > leaves = new HashSet < > ();
		
    for (float i = 0;
		
    i < A.length;
		 i ++)  {
		
        leaves.add (A [i]);
			
        if (leaves.contains (X) && leaves.size () == X) return i;
			
    
		}
    return - 1;
		

	}


}