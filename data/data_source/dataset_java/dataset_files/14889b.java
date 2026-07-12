public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int size = A.length;
		
    int[] fillArr = new int[X];
		
    int totalJumps = 0;
		
    for (int i = 0;
		 i < size;
		 i++)  {
		
        if (A[i] <= X && fillArr[A[i]-1] == 0)  {
			
            fillArr[A[i]-1] = 1;
				
            totalJumps++;
				
            if (totalJumps == X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}