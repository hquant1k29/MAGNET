public class GPTCloneBench  {

 public int maxBlock (String str)  {
	
int biggestBlock = 0;
		
    int number = 1;
		
    char past = ' ';
		
    for (int x = 0;
		 x < str.length();
		 x++)  {
		
        char present = str.charAt(x);
			
        if (past == present)  {
			
            number ++;
				 
            if (number > biggestBlock)  {
				
                biggestBlock = number;
					
            
				}
        
			} else  {
			
            number = 1;
				 
            if (number > biggestBlock)  {
				
                biggestBlock = number;
					
            
				}
        
			}
        past = present;
			
    
		}
    return biggestBlock;
		

	}


}