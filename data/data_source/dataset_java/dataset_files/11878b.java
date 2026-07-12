public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    String result = "";
		
    for (String value : input)
        result += delimiter + value;
		
    return input.length > 0 ? result.substring(delimiter.length()) : result;
		

	}


}