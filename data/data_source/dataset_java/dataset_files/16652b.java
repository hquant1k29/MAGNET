public class GPTCloneBench  {

public static String camelCaser (String input)  {
	
    return Stream.of(input.split("_"))
            .map(i -> i.substring(0, 1).toUpperCase() + i.substring(1))
            .collect(Collectors.joining());
		

	}


}