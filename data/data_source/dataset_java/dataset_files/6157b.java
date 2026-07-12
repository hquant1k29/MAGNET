public class GPTCloneBench  {

public static int countLines (String str)  {
	
    if (str == null || str.isEmpty ())  {
		
        return 0;
			
    
		}
    int lines = 1;
		
    int pos = 0;
		
    while (pos >= 0)  {
		
        pos = str.indexOf ("\n", pos);
			
        if (pos >= 0)  {
			
            lines ++;
				
            pos ++;
				
        
			}
    
		}
    return lines;
		

	}


}