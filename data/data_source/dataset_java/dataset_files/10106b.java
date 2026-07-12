public class GPTCloneBench  {

public static String removeAdjacentDuplicates(String input) {
	
    return Arrays.stream(input.split(""))
        .reduce("", (a, b) -> a.endsWith(b) ? a : a + b);
		

	}


}