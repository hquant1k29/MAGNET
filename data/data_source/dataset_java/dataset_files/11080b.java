public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Set<Integer> set = new HashSet<>();
		
    int counter = X * (X + 1) / 2;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && set.add(A[i]))  {
			
            counter -= A[i];
				
            if (counter == 0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}