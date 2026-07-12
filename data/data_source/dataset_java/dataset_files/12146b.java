public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    List<Integer> numbers = new ArrayList<>();
		
    int sumToMatch = (X * (X + 1)) / 2;
		
    int sumSoFar = 0;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!numbers.contains(A[i]))  {
			
            sumSoFar += A[i];
				
            numbers.add(A[i]);
				            if (sumSoFar == sumToMatch)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}