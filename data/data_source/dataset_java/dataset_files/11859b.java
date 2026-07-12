public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    String [] strs = str.split ("");
		
    StringBuilder sb = new StringBuilder();
		
    for (String s : strs)  {
		
        sb.append (s);
			
        sb.chars ().forEach(ch ->  {
			
            if (ch == value)
                System.out.println ("Number of Occurrence of " + (char)ch + " is:" + sb.chars ().filter (i -> i == ch).count ());
				
        
			});
			
    
		}

	}


}