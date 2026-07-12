public class GPTCloneBench  {

public static void removeDuplicates (char [] str)  {
	
    int flag = 0;
		
    for (int i = 0;
		 i < str.length;
		 i ++)  {
		
        int val = str[i] - 'a';
			
        if ((flag & (1 << val)) > 0) str[i] = 0;
			
        else flag |= 1 << val;
			
    
		}

	}


}