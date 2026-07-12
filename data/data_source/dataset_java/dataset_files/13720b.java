public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] tempArray = new int[X];
		
    int sum=0;
		
    int totalSum=(X*(X+1))/2;
		
    for(int i=0;
		 i<A.length;
		i++) {
		
        if(tempArray[A[i]-1]==0) {
			
            tempArray[A[i]-1]=A[i];
				
            sum+=A[i];
				
            if(sum==totalSum) return i;
				
        
			}
    
		}
    return -1;
		

	}


}