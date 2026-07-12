public class GPTCloneBench  {

 public static int [] removeDuplicates (int [] arr) 
 {
	 
    // Result 
    int[] whitelist = new int[arr.length];
		 
  
    int count = 0;
		
    int end = arr.length;
		
    for (int i = 0;
		 i < end;
		 i++)  
     {
		 
        boolean found = false;
			 
        for (int j = 0;
			 j < count;
			 j++) 
         {
			 
            if (whitelist[j] == arr[i]) 
             {
				 
                found = true;
					 
            
				} 
        
			} 
  
        // If not found in previously visited elements 
        if (!found) 
         {
			 
            // Add to whitelist array 
            whitelist[count] = arr[i];
				 
            count++;
				 
        
			} 
    
		}     // Copy elements from whitelist array 
    int[] tx = new int[count];
		 
    for (int i = 0;
		 i < count;
		 i++) 
     {
		 
        tx[i] = whitelist[i];
			 
    
		}     // Return new array 
    return tx;
		 

	}


}