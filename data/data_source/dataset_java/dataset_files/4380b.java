public class GPTCloneBench  {

  public static String merge (String...strings)  {
	
    int maxLength = 0;
		
    StringBuilder sb = new StringBuilder ();
		
    //find max size
    for (String s : strings) if (s.length () > maxLength) maxLength = s.length ();
		
    //loop through characters of each string 
    for (int i = 0;
		 i < maxLength;
		 i ++) 
        for (String s : strings) 
            if (s.length () > i) 
                sb.append (s.charAt (i));
		
    return sb.toString ();
		

	}


}