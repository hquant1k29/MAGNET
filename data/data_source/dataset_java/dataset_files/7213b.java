public class GPTCloneBench  {

 public static int countLines (String str)  {
	
    if (str == null || str.isEmpty ())  {
		
        return 0;
			
    
		}
    int lines = 1;
		
    int pos = 0;
		
    while (pos < str.length())  {
		
        pos = str.indexOf('\n', pos);
			
        if (pos != -1)  {
			
            lines++;
				
            pos++;
				
        
			}
    
		}
    return lines;
		

	}


}