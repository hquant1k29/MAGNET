public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	 
    String result = "";
		
    for (String value : input)  {
		
        result = result + value + delimiter;
			
    
		}
    int length = result.length();
		
    if (length > 0)  {
		
        result = result.substring(0, length - delimiter.length());
			
    
		}
    return result;
		

	}


}