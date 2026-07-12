public class GPTCloneBench  {

public static String myTrim (String input, String list)  {
	
    StringBuilder r = new StringBuilder();
		
    for (char c : input.toCharArray())  {
		
        if (!list.contains(String.valueOf(c)))  {
			
            r.append(c);
				
        
			}
    
		}
    return r.toString();
		

	}


}