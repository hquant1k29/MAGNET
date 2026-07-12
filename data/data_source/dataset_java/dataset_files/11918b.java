public class GPTCloneBench  {

public static String camelCaser (String input)  {
	
    return input.replaceAll("_([a-z])", 
                    match -> match.group(1).toUpperCase());
		

	}


}