public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    HashMap < Integer, Integer > hmap = new HashMap < Integer, Integer > ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (A [i] <= X) hmap.put(A[i], A[i]);
			 
        if (hmap.size () == X) return i;
			
    
		}
    return - 1;
		

	}


}