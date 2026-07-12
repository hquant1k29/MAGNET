public class GPTCloneBench  {

public static int solution(int X, int[] A)  {
	
    BitSet bitSet = new BitSet(X);
		
    int counter = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!bitSet.get(A[i] - 1))  {
			
            bitSet.set(A[i] - 1);
				
            counter++;
				
        
			}
        if (counter == X)
            return i;
			
    
		}
    return -1;
		

	}


}