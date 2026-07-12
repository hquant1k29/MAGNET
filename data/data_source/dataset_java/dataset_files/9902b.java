public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	 
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < input.length;
		 i++ )  {
		
        if (i == input.length - 1)  {
			
            sb.append(input[i]);
				
        
			} else  {
			
            sb.append(input[i]).append(delimiter);
				
        
			}
    
		}
    return sb.toString();
		

	}


}