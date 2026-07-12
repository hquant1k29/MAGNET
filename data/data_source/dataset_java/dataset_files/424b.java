public class GPTCloneBench  {

 public int maxBlock (String str)  {
	
int maxRepeated = 0;
		 
    int repCount = 1;
		 
    char prevCh = ' ';
		 
    for (int z = 0;
		 z < str.length();
		 z++)  {
		
        char ch = str.charAt(z);
			
        if (prevCh == ch)  {
			
            repCount++;
				
            if (repCount > maxRepeated)  {
				
                maxRepeated = repCount;
					
            
				}
        
			} else  {
			
            repCount = 1;
				 
            if (repCount > maxRepeated)  {
				
                maxRepeated = repCount;
					
            
				}
        
			}
        prevCh = ch;
			
    
		}
    return maxRepeated;
		

	}


}