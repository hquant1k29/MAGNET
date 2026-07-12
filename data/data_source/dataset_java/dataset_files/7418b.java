public class GPTCloneBench  {

 public static int countLines (String str)  {
	
    if (str == null || str.isEmpty ())  {
		
        return 0;
			
    
		}
    int lines = 0;
		
    int pos = 0;
		
    while ((pos = str.indexOf('\n', pos)) != -1)  {
		
        lines++;
			
        while (pos + 1 < str.length() && str.charAt(pos + 1) == '\n')  {
			
            pos++;
				
        
			}
    
		}
    return lines;
		

	}


}