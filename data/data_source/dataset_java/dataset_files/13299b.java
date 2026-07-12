public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum = 0;
		
    boolean[] check = new boolean[X + 1];
		
    int sumV = X * (X + 1) / 2;
		
    for(int index = 0;
		 index < A.length;
		 index++) {
		
        if(A[index] <= X && !check[A[index]]) {
			
            check[A[index]] = true;
				
            sum += A[index];
				
            if(sum == sumV)
                return index;
				
        
			}
    
		}
    return -1;
		

	}


}