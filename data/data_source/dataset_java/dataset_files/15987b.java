public class GPTCloneBench  {

  public int solution(int X, int[] A)  {
	
    BitSet bitSet = new BitSet(X);
		
    int sum = 0;
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        if(!bitSet.get(A[i]-1))  {
			
            bitSet.set(A[i]-1);
				
            sum++;
				
            if(sum == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}