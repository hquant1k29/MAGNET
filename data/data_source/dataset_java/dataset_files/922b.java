public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    BitSet bset = new BitSet ();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (A [i] <= X) bset.set (A [i]);
			
        if (bset.cardinality () == X) return i;
			
    
		}
    return - 1;
		

	}


}