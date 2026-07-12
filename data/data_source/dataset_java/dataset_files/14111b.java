public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] counter = new int[X + 1];
		
    int sum = (X * (X + 1)) / 2;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(counter[A[i]] == 0)  {
			
            sum -= A[i];
				
            counter[A[i]] = 1;
				
        
			}
        if (sum == 0) return i;
			
    
		}
    return -1;
		

	}


}