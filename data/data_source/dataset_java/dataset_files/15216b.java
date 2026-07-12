public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    int[] check = new int[X+1];
		
    int uniqCnt = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i] <= X && check[A[i]] == 0) {
			
            check[A[i]]++;
				
            uniqCnt += A[i];
				
        
			}
        if(uniqCnt == (X*(X+1)) / 2) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}