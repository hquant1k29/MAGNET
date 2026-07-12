public class GPTCloneBench  {

 public static String myTrim (String input, String list)  {
	
    return Arrays.stream(input.split(""))
            .filter(s -> !list.contains(s))
            .collect(Collectors.joining());
		

	}


}