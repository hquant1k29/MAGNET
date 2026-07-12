public class GPTCloneBench  {

public static String camelCaser(String input)  {
	
    return Pattern.compile("_")
     .splitAsStream(input)
     .map(word -> word.substring(0,1).toUpperCase()+word.substring(1))
     .collect(Collectors.joining());
		

	}


}