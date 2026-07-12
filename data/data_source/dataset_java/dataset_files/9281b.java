public class GPTCloneBench  {

 static String removeDuplicates (String s)  {
	
    StringBuilder noDupes = new StringBuilder ();
		
    for (char c : s.toCharArray())
        if (noDupes.indexOf (String.valueOf(c)) == - 1)  {
		
            noDupes.append (c);
			
        
		}
    return noDupes.toString ();
		

	}


}