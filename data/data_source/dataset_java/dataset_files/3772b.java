public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    BitSet leaves = new BitSet();
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        leaves.set (A [i]);
			
        if (leaves.get (X) && leaves.cardinality () == X) return i;
			
    
		}
    return - 1;
		

	}


}