public class GPTCloneBench  {

public int solution (int X, int[] A)  {
	
    boolean[] check = new boolean[A.length+1];
		
    int sum = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(!check[A[i]]) {
			
            check[A[i]] = true;
				
            sum++;
				
        
			}
        if(sum == X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}