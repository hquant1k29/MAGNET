public class GPTCloneBench  {

public static String camelCaser (String input)  {
	
    String result = "";
		
    for (String s : input.split("_"))  {
		
      result += s.length() > 1 
                  ? s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase()
                  : s.toUpperCase();
			
    
		}
    return result;
		

	}


}