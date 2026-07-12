public class GPTCloneBench  {

public static int countLines (String str)  {
	
    int lines = 1;
		    if(str == null || str.isEmpty()) {
		
        return 0;
			
    
		}    for(int pos = 0;
		 pos < str.length()-1;
		 pos++) {
		
        char c = str.charAt(pos);
			
        if(c == '\n')  {
			
            lines++;
				
        
			}
    
		}
    
    return lines;
		

	}


}