public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] check = new int[X];
		
    int sum = -X;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(check[A[i]-1]++ == 0) sum += A[i];
			
        if(sum == 0) return i;
			
    
		}
    return -1;
		

	}


}