public class GPTCloneBench  {

 public int maxBlock (String str)  {
	
int max = 0;
		
    int total = 1;
		
    char prev = ' ';
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        char curr = str.charAt(i);
			
        if (curr == prev)  {
			
            total++;
				
            if (total > max)  {
				
                max = total;
					
            
				}
        
			}
        else  {
			
            total = 1;
				
            if (total > max)  {
				
                max = total;
					
            
				}
        
			}
        prev = curr;
			
    
		}
    return max;
		

	}


}