public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int ans = -1;
		
    Set<Integer> check = new HashSet<>(X);
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i] <= X) check.add(A[i]);
			
        if(check.size() == X)  {
			
            ans = i;
				
            break;
				
        
			}
    
		}
    return ans;
		

	}


}