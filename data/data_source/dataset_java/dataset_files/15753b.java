public class GPTCloneBench  {

 public static String myTrim (String input, String list)  {
	
    HashSet<String> set = new HashSet<String>(Arrays.asList(list.split("")));
		
    return input.replaceAll("[" + String.join("", set) + "]", "");
		

	}


}