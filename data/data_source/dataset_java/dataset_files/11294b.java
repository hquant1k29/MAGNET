public class GPTCloneBench  {

public static String camelCaser (String input)  {
	
    StringBuilder sb = new StringBuilder ();
		
    for (String word : input.split ("_")) {
		
        sb.append (Character.toUpperCase(word.charAt(0))).append (word.substring(1));
			
    
		}
    return sb.toString();
		

	}


}