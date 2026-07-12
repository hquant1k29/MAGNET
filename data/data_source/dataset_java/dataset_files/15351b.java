public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    String result = "";
		
    for (int i = 0;
		 i < input.length - 1;
		 i++)  {
		
        result += input[i] + delimiter;
			
    
		}
    if (input.length > 0)  {
		
        result += input[input.length - 1];
			
    
		}
    return result;
		

	}


}