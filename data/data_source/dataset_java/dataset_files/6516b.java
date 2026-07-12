public class GPTCloneBench  {

 public static int countLines (String str)  {
	
    if (str == null || str.isEmpty ())  {
		
        return 0;
			
    
		}
    int lines = 0;
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        if (str.charAt(i) == '\n')  {
			
            lines++;
				
            while (i < str.length() - 1 && str.charAt(i + 1) == '\n')  {
				
                i++;
					
            
				}
        
			}
    
		}
    return lines;
		

	}


}