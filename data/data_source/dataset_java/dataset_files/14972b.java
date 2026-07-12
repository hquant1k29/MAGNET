public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sum1 = (1 + X) * X / 2;
		
    int sum2 = 0;
		
    int i = 0;
		
    while(i < A.length)  {
		
        if(set.add(A[i]))  {
			
            sum2 += A[i];
				
            if(sum1 == sum2) return i;
				
        
			}
        i++;
			
    
		}
    return -1;
		

	}


}