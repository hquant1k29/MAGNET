public class GPTCloneBench  {

 public static int countLines (String str)  {
	
    if (str == null || str.isEmpty())  {
		
        return 0;
			
    
		}
    int lines = 1;
		
    int index = 0;
		
    int last_index = 0;
		    while(index != -1) {
		
        last_index = index;
			
        index = str.indexOf('\n', index);
			
        if (index != -1) {
			
            lines++;
				
            index++;
				
        
			}
    
		}
    return lines;
		

	}


}