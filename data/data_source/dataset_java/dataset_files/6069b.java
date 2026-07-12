public class GPTCloneBench  {

public int solution (int [] A)  {
	
    int [] mark = new int [A.length + 1];
		
    int perm = 1;
		
    for (int i = 0;
		 i < A.length;
		 ++ i)  {
		
        int value = A [i];
			
        if (value >= mark.length)  {
			
            perm = 0;
				 
            break;
				
        
			}
        if (mark [value] == 0)  {
			
            mark [value] = 1;
				
        
			} else  {
			
            perm = 0;
				
            break;
				
        
			}
    
		}
    return perm;
		

	}


}