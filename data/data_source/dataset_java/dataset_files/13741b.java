public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] check = new boolean[X + 1];
		
    int sum = (1 + X) * X / 2;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!check[A[i]])  {
			
            check[A[i]] = true;
				
            sum -= A[i];
				
            if (sum == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}