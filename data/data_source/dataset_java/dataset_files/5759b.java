public class GPTCloneBench  {

public static String removeAdjacentDuplicates (String input)  {
	
    if (input.length () <= 1) 
        return input;
		
    StringBuilder str = new StringBuilder ();
		
    str.append (input.charAt (0));
		
    for (int i = 1;
		 i<input.length();
		 i++)  {
		
        if (input.charAt (i) != input.charAt (i - 1)) 
            str.append (input.charAt (i));
			
    
		}
    return str.toString ();
		

	}


}