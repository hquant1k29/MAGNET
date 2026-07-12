public class GPTCloneBench  {

 public static String myTrim (String input, String list)  {
	
   return IntStream.range(0, input.length())
            .mapToObj(i -> input.charAt(i))
            .filter(c -> list.indexOf(c) < 0)
            .map(String::valueOf)
            .collect(Collectors.joining());
		

	}


}