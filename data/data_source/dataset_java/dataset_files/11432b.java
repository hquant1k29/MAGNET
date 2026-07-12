public class GPTCloneBench  {

public static void removeDuplicates6 (char [] str)  {
	
    int j = 0;
		
    for (int i = 1;
		 i < str.length;
		 i++)  {
		
        if (str[j] != str[i])  {
			
            str[++j] = str[i];
				
        
			}
    
		}
    while (++j < str.length)  {
		
        str[j] = 0;
			
    
		}

	}


}