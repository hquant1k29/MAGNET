public class GPTCloneBench  {

public static int [] removeDuplicates (int [] arr)  {
	
    int end = arr.length;
		
    for (int i = 0;
		
    i < end - 1;
		 i ++)  {
		
        for (int j = i + 1;
			
        j < end;
			 j ++)  {
			
            if (arr [i] == arr [j])  {
				
                for (int k = j;
					
                 k < end - 1;
					 k ++)  {
					
                    arr [k] = arr [k + 1];
						
                
					}
                end --;
					
            
				}
        
			}
    
		}
    int [] whitelist = new int [end];
		
    System.arraycopy (arr, 0, whitelist, 0, end);
		
    return whitelist;
		

	}


}