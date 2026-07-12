public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] arrNew = new int[X];
		
    int jumpsSum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (arrNew[A[i] - 1] == 0)  {
			
            arrNew[A[i] - 1]++;
				
            jumpsSum++;
				
            if (jumpsSum == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}