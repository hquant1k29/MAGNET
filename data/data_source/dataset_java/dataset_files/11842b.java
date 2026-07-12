public class GPTCloneBench  {

public int solution(int X, int[] A) {
	
    int sum = 0;
		
    for (int i=1;
		 i<=X;
		 ++i) sum -= i;
		
    for (int i=0;
		 i<A.length;
		 ++i)  {
		
        if (A[i]<=X) sum += A[i];
			
        if (sum==0) return i;
			
    
		}
    return -1;
		

	}


}