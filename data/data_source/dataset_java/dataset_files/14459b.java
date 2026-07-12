public class GPTCloneBench  {

public String longestSequenceOfChar (String str)  {
	
    char[] chars = str.toCharArray();
		
    int start = 0;
		
    int end = 0;
		
    int max = 0;
		
    int last = 0;
		
    for(int i = 1;
		 i < chars.length;
		 i++) {
		
        if(chars[i] != chars[i-1]) {
			
            int length = i - last;
				
            if(length > max) {
				
                max = length;
					
                start = last;
					
                end = i;
					
            
				}
            last = i;
				
        
			}
    
		}
    return str.substring(start, end);
		

	}


}