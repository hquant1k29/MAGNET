public class GPTCloneBench  {

static String removeDuplicates (String s)  {
	
    StringBuilder noDupes = new StringBuilder ();
		
    for (String str : s.split (""))  {
		
        if (noDupes.indexOf (str) == - 1)  {
			
            noDupes.append (str);
				
        
			}
    
		}
    return noDupes.toString ();
		

	}


}