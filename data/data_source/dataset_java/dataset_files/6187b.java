public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum = 0;
		
    List<Integer> list = new ArrayList<>();
		
    int sumV = X*(X+1)/2;
		
    for(int index = 0;
		 index < A.length;
		 index++)  {
		
        if(A[index] <= X && !list.contains(A[index]))  {
			
            sum += A[index];
				
            list.add(A[index]);
				
            if(sum == sumV) {
				
                return index;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}