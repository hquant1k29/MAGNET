public class GPTCloneBench  {

public static void removeDuplicates (char [] str)  {
	
    int checker = 0;
		
    for (int i = 0;
		 i < str.length;
		 i ++)  {
		
        int value = str[i] - 'a';
			
        if ((checker & (1 << value)) > 0) str[i] = 0;
			
        else checker |= 1 << value;
			
    
		}

	}


}