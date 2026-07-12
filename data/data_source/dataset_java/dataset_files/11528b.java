public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    BitSet set = new BitSet();
		
    long sum1 = X*(X+1)/2, sum2 = 0l;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!set.get(A[i]))  {
			
            sum2 += A[i];
				
            set.set(A[i]);
				
            if (sum1 == sum2) return i;
				
        
			}
    
		}
    return -1;
		

	}


}