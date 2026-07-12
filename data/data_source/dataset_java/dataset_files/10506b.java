public class GPTCloneBench  {

public int solution (int X, int[] A)  {
	
    int[] check = new int[X+1];
		
    int missing = X;
		
    for(int i = 0;
		 i < A.length;
		 ++i) {
		
        if(A[i] <= X && check[A[i]] == 0) {
			
            missing--;
				
            check[A[i]] = 1;
				
        
			}
        if(missing == 0) return i;
			
    
		}
    return -1;
		

	}


}