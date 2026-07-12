public class GPTCloneBench  {

 public int maxBlock (String str)  {
	
int maxLength = 0;
		 
    int currentLength = 1;
		 
    char lastChar = ' ';
		 
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        char curr = str.charAt(i);
			
        if (lastChar == curr)  {
			 
            currentLength++;
				 
            if (currentLength > maxLength)  {
				
                maxLength = currentLength;
					 
            
				} 
        
			} else  {
			 
            currentLength = 1;
				 
            if (currentLength > maxLength)  {
				
                maxLength = currentLength;
					 
            
				} 
        
			}
        lastChar = curr;
			 
    
		}
    return maxLength;
		

	}


}