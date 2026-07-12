public class GPTCloneBench  {

 public static int countLines (String str)  {
	
    if (str == null || str.isEmpty ())  {
		
        return 0;
			
    
		}
    int lines = 0;
		
    for (Character ch : str.toCharArray())  {
		
        if (ch == '\n')  {
			
            lines++;
				
        
			}
    
		}
    return lines;
		

	}


}