public class GPTCloneBench  {

public static String myTrim (String input, String list)  {
	
    String r = input;
		
    for (char c : list.toCharArray())  {
		
        r = r.replace(String.valueOf(c), "");
			
    
		}
    return r;
		

	}


}