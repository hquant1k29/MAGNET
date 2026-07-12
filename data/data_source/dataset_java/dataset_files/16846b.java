public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < input.length-1;
		 i++)  {
		
        sb.append(input[i]);
			
        sb.append(delimiter);
			
    
		}
    sb.append(input[input.length-1]);
		
    return sb.toString();
		

	}


}