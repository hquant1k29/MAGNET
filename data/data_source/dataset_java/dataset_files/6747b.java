public class GPTCloneBench  {

 static int countClamps(int[] arr)  {
	
    int result = 0;
		
    int last = arr[0];
		
    
    boolean repeated = false;
		
    
    for(int i = 1;
		 i < arr.length;
		 i++)  {
		
        if(arr[i] == last)  {
			
            if(!repeated)  {
				
                result++;
					
                repeated = true;
					
            
				}
        
			} else  {
			
            last = arr[i];
				
            repeated = false;
				
        
			}
    
		}
    
    return result;
		

	}


}