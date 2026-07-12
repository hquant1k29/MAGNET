public class GPTCloneBench  {

public static void removeDuplicates9 (char [] str)  {
	
    int j = 0;
		
    for (int i = 0;
		 i < str.length;
		 i++)  {
		
        if (i == j || str[i] != str[j - 1])  {
			
            str[j++] = str[i];
				
        
			}
    
		}
    while (j < str.length)  {
		
        str[j++] = 0;
			
    
		}

	}


}