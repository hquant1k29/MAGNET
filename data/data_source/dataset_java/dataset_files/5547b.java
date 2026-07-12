public class GPTCloneBench  {

public static int countLines (String str)  {
	
    int lines = 1;
		    if(str == null || str.isEmpty()) {
		
        return 0;
			
    
		}    for(int pos = 0;
		 pos < str.length();
		 pos++) {
		
        if(str.substring(pos, pos+1).equals("\n"))  {
			
            lines++;
				
        
			}
    
		}
    
    return lines;
		

	}


}