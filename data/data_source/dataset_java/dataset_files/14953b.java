public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int result = -1, sum = 0;
		
    int[] check = new int[X];
		
    for(int index = 0;
		 index < A.length;
		 index++)  {
		
        if(A[index]<=X && check[A[index]-1]==0)  {
			
            sum += A[index];
				
            check[A[index]-1]++;
				
        
			}
        if(sum == (X*(X + 1) / 2))  {
			
            return index;
				
        
			}
    
		}
    return result;
		

	}


}