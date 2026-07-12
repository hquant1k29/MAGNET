public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    StringBuilder result = new StringBuilder();
		
    for (String s : input)  {
		
        result.append(s).append(delimiter);
			
    
		}
    return result.substring(0, result.length() - delimiter.length());
		

	}


}