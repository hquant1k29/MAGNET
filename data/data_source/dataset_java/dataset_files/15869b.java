public class GPTCloneBench  {

  public static String merge (String...strings)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int maxSize = 0;
		
    //find the maximum length string
    for (String s : strings) 
        maxSize = Math.max(maxSize, s.length());
		
    //add characters to the string builder for each string in the array
    for (int i = 0;
		 i < maxSize;
		 i++)
        for(String s: strings)          
            if(i < s.length())
                sb.append(s.charAt(i));
		
    return sb.toString();
		

	}


}