public class GPTCloneBench  {

 public static String merge (String...strings)  {
	
    String output = "";
		
    int maxLength = 0;
		
    for (String s : strings) if (s.length() > maxLength) maxLength = s.length();
		
    for (int k = 0;
		 k < maxLength;
		 k++) 
        for (int i = 0;
		 i < strings.length;
		 i++)
            if (strings[i].length() > k)
                output+= strings[i].charAt(k);
		
    return output;
		

	}


}