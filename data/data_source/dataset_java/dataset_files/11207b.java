public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] isFilled = new int[X];
		
    int count = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (isFilled[A[i] - 1] == 0)  {
			
            isFilled[A[i] - 1] = 1;
				
            count++;
				
            if (count == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}