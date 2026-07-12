public class GPTCloneBench  {

public String getName(String input)  {
	
    String output;
		
    boolean negative = input.charAt(0) == '-';
		
    output = processor.getName(negative ? input.substring(1) : input);
		
    return negative ? addNegativePrefix(output) : output;
		

	}


}