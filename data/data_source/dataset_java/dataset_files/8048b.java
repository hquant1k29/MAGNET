public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    int [] marks = new int[X + 1];
		
    int count = 0;
		
    for(int i = 0;
		 i< A.length;
		 i++) {
		
        if(marks[A[i]] == 0) {
			
            marks[A[i]] = 1;
				
            count ++;
				
            if(count == X) {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}