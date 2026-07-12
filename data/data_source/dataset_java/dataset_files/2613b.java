public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    TreeSet < Integer > tset = new TreeSet < Integer > ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (A [i] <= X) tset.add (A [i]);
			
        if (tset.size () == X) return i;
			
    
		}
    return - 1;
		

	}


}