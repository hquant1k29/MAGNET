public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    BitSet bits = new BitSet(X);
		
    int i = 0;
		
    for (int a : A)  {
		
        if (a <= X)  {
			
            bits.set(a-1);
				
        
			}
        if (bits.cardinality() == X)  {
			
            return i;
				
        
			}
        ++i;
			
    
		}
    return -1;
		

	}


}