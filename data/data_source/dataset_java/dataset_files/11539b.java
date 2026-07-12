public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] check = new int[X];
		
    int jumps = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (check[A[i]-1] == 0)  {
			
            check[A[i]-1]++;
				
            jumps++;
				
            if (jumps == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}