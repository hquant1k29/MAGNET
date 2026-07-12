public class GPTCloneBench  {

 public static String myTrim(String input, String list)  {
	
    String r = "";
		
    for (int i = 0;
		 i < input.length();
		 i++)  {
		
        if (!list.contains(Character.toString(input.charAt(i))))
            r += Character.toString(input.charAt(i));
			
    
		}
    return r;
		

	}


}