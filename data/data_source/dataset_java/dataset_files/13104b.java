public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum1 = IntStream.rangeClosed(0, X).sum();
		
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(set.add(A[i]))  {
			
            if (sum1 == (sum1 += A[i]))  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}