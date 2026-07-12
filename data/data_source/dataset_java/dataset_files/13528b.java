public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    BitSet bitset = new BitSet(X+1);
		
    int sum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && !bitset.get(A[i]))  {
			
            bitset.set(A[i]);
				
            sum += A[i];
				
            if (sum == (X * (X + 1)) / 2) return i;
				
        
			}
    
		}
    return -1;
		

	}


}