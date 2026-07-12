public class GPTCloneBench  {

 public int maxBlock (String str)  {
	
int maxBlock = 0;
		
    int count = 1;
		
    char last = ' ';
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        char character = str.charAt(i);
			
        if (last == character)  {
			
            count++;
				
            if (count > maxBlock)  {
				
                maxBlock = count;
					
            
				}
        
			} else  {
			
            count = 1;
				
            if (count > maxBlock)  {
				
                maxBlock = count;
					
            
				}
        
			}
        last = character;
			
    
		}
    return maxBlock;
		

	}


}