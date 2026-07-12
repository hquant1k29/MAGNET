public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    HashSet<Integer> hashSet = new HashSet<>();
		
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i] <= searchedValue && !hashSet.contains(A[i]))  {
			
            sum += A[i];
				
            if(sum == sumV)  {
				
                return i;
					
            
				}
            hashSet.add(A[i]);
				
        
			}
    
		}
    return -1;
		

	}


}