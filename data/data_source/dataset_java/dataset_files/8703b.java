public class GPTCloneBench  {

 public static String merge (String...strings)  {
	 
    StringBuilder result = new StringBuilder();
		 
    int maxLength = 0;
		 
    for (String s : strings) 
        if (s.length() > maxLength) 
            maxLength = s.length();
		
    for (int i = 0;
		 i < maxLength;
		 i++) 
        for (int k = 0;
		 k < strings.length;
		 k++) 
            if (strings[k].length() > i) 
                result.append(strings[k].charAt(i));
		
    return result.toString();
		

	}


}