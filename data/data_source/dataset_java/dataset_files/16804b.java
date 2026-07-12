public class GPTCloneBench  {

public static void removeDuplicates3 (char [] str)  {
	
    int j = 0;
		
    for (int i = 0;
		 i < str.length;
		 i ++)  {
		
        if (str[i] != 0)  {
			
            str[j++] = str[i];
				
        
			}
    
		}
    while (j < str.length)  {
		
        str[j++] = 0;
			
    
		}

	}


}