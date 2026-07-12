public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int leafCounter = 0;
		
    int[] leafArray = new int[A.length+1];
		    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(A[i] <= X) {
			
            if (leafArray[A[i]] == 0)  {
				
                leafCounter++;
					
                leafArray [A[i]] = 1;
					
            
				}
            if (leafCounter == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}