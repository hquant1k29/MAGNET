public class GPTCloneBench  {

public static String removeAdjacentDuplicates(String input) {
	
    return input.replaceAll("(.)\\1+", "$1");
		

	}


}