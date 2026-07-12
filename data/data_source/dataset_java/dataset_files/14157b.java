public class GPTCloneBench  {

public String longestSequenceOfChar(String str)  {
	
    int maxCount = 0;
		
    char maxChar = ' ';
		
    int count = 1;
		
    for (int i = 1;
		 i < str.length();
		 i++)  {
		
        if (str.charAt(i) == str.charAt(i - 1)) {
			
            count++;
				
        
			} else {
			
            if (count > maxCount)  {
				
                maxCount = count;
					
                maxChar = str.charAt(i - 1);
					
            
				}
            count = 1;
				
        
			}
    
		}
    if (count > maxCount)  {
		
        maxCount = count;
			
        maxChar = str.charAt(str.length() - 1);
			
    
		}
    return String.valueOf(maxChar).repeat(maxCount);
		

	}


}