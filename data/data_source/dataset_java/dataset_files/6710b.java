public class GPTCloneBench  {

  static int countClamps(int[] array)  {
	
    int clamps = 0;
		
    int prev = array[0];
		
    boolean isSame = false;
		    for (int i = 0;
		 i < array.length;
		 i++)  {
		
        if (array[i] == prev)  {
			
            if (!isSame)  {
				
                clamps++;
					
                isSame = true;
					
            
				}
        
			} else  {
			
            prev = array[i];
				
            isSame = false;
				
        
			}
    
		}
    return clamps;
		

	}


}