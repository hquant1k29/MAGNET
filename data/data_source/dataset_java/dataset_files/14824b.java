public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Boolean[] leaf = new Boolean[X+1];
		
    int counter = 0;
		
    Integer result = -1;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(A[i]<= X && leaf[A[i]] == null)  {
			
            leaf[A[i]] = true;
				
            counter++;
				
        
			}
        if(counter == X) {
			
            result = i;
				
            break;
				
        
			}
    
		}
    return result;
		

	}


}