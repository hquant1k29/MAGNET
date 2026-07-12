public class GPTCloneBench  {

 public static boolean twoDuplicates(int[] values)  {
	
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        int cnt = 0;
			
        for (int j = i + 1;
			 j < values.length;
			 j++)  {
			
            if (values[i] == values[j])  {
				
                cnt++;
					
                if (cnt > 1)  {
					
                    return true;
						
                
					}
            
				}
        
			}
    
		}
    return false;
		

	}


}