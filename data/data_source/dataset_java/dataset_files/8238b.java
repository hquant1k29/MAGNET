public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    BitSet visited = new BitSet(X + 1);
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		 i <= X;
		 i ++)  {
		
        sum1 += i;
			
    
		}
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (!visited.get(A[i]))  {
			
            visited.set(A[i]);
				
            sum2 += A[i];
				
            if (sum1 == sum2)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}