public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sumV = X * (1 + X) / 2;
		
    int sum = 0;
		
    Set<Integer> set = new HashSet<>();
		
    for(int index = 0;
		 index < A.length;
		 index++) {
		
        if(A[index] <= X && set.add(A[index])) {
			
            sum += A[index];
				
            if(sum == sumV)
                return index;
				
        
			}
    
		}
    return -1;
		

	}


}