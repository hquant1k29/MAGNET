public class GPTCloneBench  {

public static String removeAdjacentDuplicates(String input)  {
	
    String output = "" + input.charAt(0);
		
    for (int i = 1;
		 i < input.length();
		 i++)
        if (input.charAt(i) != input.charAt(i - 1))
            output = output.concat(Character.toString(input.charAt(i)));
		
    return output;
		

	}


}