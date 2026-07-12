public class GPTCloneBench  {

static int countClamps (int [] arr)  {
	
    int result = 0;
		
    int prev = arr[0];
		
    boolean same = false;
		
    for (int i = 1;
		
    i < arr.length;
		 i ++)  {
		
        if (arr [i] == prev)  {
			
            if (! same)  {
				
                result ++;
					
                same = true;
					
            
				}
        
			} else  {
			
            prev = arr [i];
				
            same = false;
				
        
			}
    
		}
    return result;
		

	}


}