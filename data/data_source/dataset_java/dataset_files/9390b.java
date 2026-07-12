public class GPTCloneBench  {

  static int countClamps(int[] arr)  {
	
    int count = 0;
		
    int prev = arr[0];
		
    boolean match = false;
		
    for(int i = 1;
		 i < arr.length;
		 i++)  {
		
        if(arr[i] == prev)  {
			
            if(!match)  {
				
                count++;
					
                match = true;
					
            
				}
        
			}
        else  {
			
            prev = arr[i];
				
            match = false;
				
        
			}
    
		}
    return count;
		

	}


}