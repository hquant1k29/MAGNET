public class GPTCloneBench  {

public static int countLines(String str)  {
	
    if (str == null || str.isEmpty())
        return 0;
		    char[] ch = str.toCharArray();
		
    int count = 1;
		    for (char c : ch)  {
		
        if (c == '\n')
            count++;
			
    
		}
    return count;
		

	}


}