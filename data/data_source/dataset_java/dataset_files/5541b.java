public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    HashMap < Integer, Boolean> hmap = new HashMap < Integer, Boolean>();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (A [i] <= X) hmap.put(A[i], true);
			
        if (hmap.size () == X) return i;
			
    
		}
    return - 1;
		

	}


}