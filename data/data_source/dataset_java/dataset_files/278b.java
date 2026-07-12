public class GPTCloneBench  {

public int solution3 (int X, int [] A)  {
	
    Set < Integer > leaves = new TreeSet < > ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        leaves.add (A [i]);
			
        if (leaves.contains (X) && leaves.size () == X) return i;
			
    
		}
    return - 1;
		

	}


}