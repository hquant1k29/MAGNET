public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] array = new int[X];
		
    int counter = 0;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(array[A[i]-1] == 0) {
			
            array[A[i]-1] = 1;
				
            counter++;
				
            if(counter == X) return i;
				
        
			}
    
		}
    return -1;
		

	}


}