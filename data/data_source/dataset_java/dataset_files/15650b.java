public class GPTCloneBench  {

 public static String myTrim (String input, String list)  {
	
    return input.replaceAll("[" + Pattern.quote(list) + "]", "");
		

	}


}