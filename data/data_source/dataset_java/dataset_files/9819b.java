public class GPTCloneBench  {

public static void removeDuplicates(char[] str) 
 {
	 
    int map = 0;
		 
    for (int i = 0;
		 i < str.length;
		 i++) 
     {
		 
        int x = str[i] - 'a';
			 
        if ((map & (1 << x)) > 0) 
            str[i] = '\0';
			 
        else 
            map = map | (1 << x);
			 
    
		} 

	}


}