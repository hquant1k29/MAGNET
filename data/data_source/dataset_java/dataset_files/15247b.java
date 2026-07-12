public class GPTCloneBench  {

public static void removeDuplicates5 (char [] str)  {
	
    int j = 0;
		
    for (char c : str)  {
		
        if (str[j - 1] != c)  {
			
            str[j++] = c;
				
        
			}
    
		}
    while (j < str.length)  {
		
        str[j++] = 0;
			
    
		}

	}


}