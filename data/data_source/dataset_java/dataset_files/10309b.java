public class GPTCloneBench  {

 public static String myTrim (String input, String list)  {
	
    return input.chars()
            .mapToObj(i -> (char)i)
            .filter(c -> list.indexOf(c) == -1)
            .map(String::valueOf)
            .collect(Collectors.joining());
		

	}


}