public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    if (input == null || input.length == 0)
        return "";
		
    StringBuilder sb = new StringBuilder(input[0]);
		
    for (int i = 1;
		 i < input.length;
		 i++)  {
		
        sb.append(delimiter);
			
        sb.append(input[i]);
			
    
		}
    return sb.toString();
		

	}


}