public class GPTCloneBench  {

 public int maxBlock (String str)  {
	
int maxBlockSize = 0;
		
    int numberInBlock = 1;
		 
    char prevCharacter = ' ';
		
    for (int y = 0;
		 y < str.length();
		 y++)  {
		
        char currentCharacter = str.charAt(y);
			
        if (prevCharacter == currentCharacter)  {
			
            numberInBlock++;
				
            if (numberInBlock > maxBlockSize)  {
				
                maxBlockSize = numberInBlock;
					
            
				}
        
			} else  {
			 
            numberInBlock = 1;
				
            if (numberInBlock > maxBlockSize)  {
				
                maxBlockSize = numberInBlock;
					
            
				}
        
			}
        prevCharacter = currentCharacter;
			
    
		}
    return maxBlockSize;
		

	}


}