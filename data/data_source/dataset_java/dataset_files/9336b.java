public class GPTCloneBench  {

 public static String merge (String...strings)  {
	 
    StringBuilder output = new StringBuilder();
		
    int maxLength = 0;
		
    for (String s : strings) if (s.length () > maxLength) maxLength = s.length ();
		
    for (int k = 0;
		 k < maxLength;
		 k++) 
        for (int i = 0;
		 i < strings.length;
		 i++)
          if (strings[i].length() > k) output.append(strings[i].charAt(k));
		
    return output.toString();
		 

	} 


}