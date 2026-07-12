public class GPTCloneBench  {

public String longestSequenceOfChar (String str)  {
	
    String result = "";
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        int j = i;
			
        while (j < str.length() && str.charAt(i) == str.charAt(j)) j++;
			
        if (j - i > result.length()) result = str.substring(i, j);
			
    
		}
    return result;
		

	}


}