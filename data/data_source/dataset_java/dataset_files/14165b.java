public class GPTCloneBench  {

public static void removeDuplicates8 (char [] str)  {
	
    int n = str.length;
		
    int j = 0;
		
    for (int i = 0;
		 i < n;
		 i++)
        if (i == n - 1 || str[i] != str[i + 1])
            str[j++] = str[i];
		
    Arrays.fill(str, j, n, (char)0);
		

	}


}