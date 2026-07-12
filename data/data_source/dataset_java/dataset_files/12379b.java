public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    int n = A.length;
		 
    int total = X * (X + 1) / 2;
		
    boolean[] check = new boolean[X+1];
		
    int sum = 0;
		
    for(int i = 0;
		 i < n;
		 i++) {
		
        if(A[i] <= X && !check[A[i]]) {
			
            check[A[i]] = true;
				
            sum += A[i];
				
        
			}
        if(sum == total) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}