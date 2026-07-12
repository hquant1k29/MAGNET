public class GPTCloneBench  {

 public static boolean twoDuplicates(int[] values)  {
	
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
      int count = 0;
			
      int valueToCheck = values[i];
			
      for (int j = i + 1;
			 j < values.length;
			 j++ )  {
			
          if (valueToCheck == values[j])  {
				
              count++;
					
              if (count == 2)  {
					
                  return true;
						
              
					}
          
				}
      
			}
    
		}
    return false;
		

	}


}