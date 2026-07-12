public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] p = new int[X];
		
    int sum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (p[A[i] - 1] == 0)  {
			
            p[A[i] - 1]++;
				
            sum++;
				
        
			}
        if (sum == X)
            return i;
			
    
		}
    return -1;
		

	}


}