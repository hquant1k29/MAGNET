public class GPTCloneBench  {

public static int countLines (String str)  {
	
    if (str == null || str.isEmpty ())  {
		
        return 0;
			
    
		}
    int lines = 1;
		
    int pos = 0;
		
    while (true)  {
		
        pos = str.indexOf ("\n", pos);
			
        if (pos == -1) break;
			
        lines ++;
			
        pos ++;
			
    
		}
    return lines;
		

	}


}