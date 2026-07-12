public class GPTCloneBench  {

public static void removeDuplicates7 (char [] str)  {
	
    int j = 0;
		
    Arrays.sort(str);
		
    for (int i = 0;
		 i < str.length - 1;
		 i++)
        if (str[i] != str[i + 1])
            str[j++] = str[i];
		
    str[j] = str[str.length - 1];
		

	}


}