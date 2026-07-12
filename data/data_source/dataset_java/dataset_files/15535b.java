public class GPTCloneBench  {

public static int countLines(String str)  {
	
    if (str == null || str.isEmpty())
        return 0;
		    int lines = 1;
		
    int offset = -1;
		
    while ((offset = str.indexOf("\n", offset + 1)) != -1)  {
		
        ++lines;
			
    
		}    return lines;
		

	}


}