public class GPTCloneBench  {

public String longestSequenceOfChar (String str)  {
	
    int maxLength = 0, length = 1, start = 0;
		
    for(int i = 1;
		 i < str.length();
		 i++) {
		
        if(str.charAt(i) != str.charAt(i - 1)) {
			
            if(length > maxLength) {
				
                maxLength = length;
					
                start = i - maxLength;
					
            
				}
            length = 1;
				
        
			} else  {
			
            length++;
				
        
			}
    
		}
    if(length > maxLength)  {
		 start = str.length() - length;
			 
		}
    return str.substring(start, start + maxLength);
		

	}


}