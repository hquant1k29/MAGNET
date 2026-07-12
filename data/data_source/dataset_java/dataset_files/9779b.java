public class GPTCloneBench  {

public static void removeDuplicates (char [] str)  {
	
    int bitfield = 0;
		
    for (int i = 0;
		
    i < str.length;
		 i++)  {
		
        int charAsInt = str[i] - 'a';
			
        if ((bitfield & (1 << charAsInt)) > 0) str[i] = 0;
			
        else  bitfield |= 1 << charAsInt;
			
    
		}

	}


}