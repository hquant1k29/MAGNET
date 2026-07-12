public class GPTCloneBench  {

  static int countClamps(int[] array)  {
	
    int result = 0;
		
    int store = array[0];
		
    boolean match = false;
		
    for(int i=1;
		 i<array.length;
		 i++)  {
		
        if(array[i] == store)  {
			
            if(!match)  {
				
                result++;
					
                match = true;
					
            
				}
        
			} else  {
			
            store = array[i];
				
            match = false;
				
        
			}
    
		}
    return result;
		

	}


}