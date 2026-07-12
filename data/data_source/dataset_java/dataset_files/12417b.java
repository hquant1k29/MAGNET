public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	   
    BitSet bitset = new BitSet(X);
		
    int count = 0;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i] <= X && bitset.get(A[i]) == false) {
			
            bitset.set(A[i]);
				
            count++;
				
            if(count == X) return i;
				
        
			}
    
		}        
    return -1;
		

	}


}