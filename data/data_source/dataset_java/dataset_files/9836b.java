public class GPTCloneBench  {

public static void removeDuplicates (char [] str)  {
	
    int bitmask = 0;
		
    for (int i = 0;
		
    i < str.length;
		 i++)  {
		
        int charAsInt = str[i] - 'a';
			
        if ((bitmask & (1 << charAsInt)) == 0) bitmask |= 1 << charAsInt;
			
        else str[i] = 0;
			
    
		}

	}


}