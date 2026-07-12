public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    BitSet bitSet = new BitSet(X);
		
    int sum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && !bitSet.get(A[i]))  {
			
            bitSet.set(A[i]);
				
            sum+=A[i];
				
            if (sum == X * (X+1) / 2) 
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}