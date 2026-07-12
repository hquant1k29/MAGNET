public class GPTCloneBench  {

private String join(String[] input, String delimiter)  {
	
    StringBuffer sb = new StringBuffer();
		
    for (int i = 0;
		 i < input.length;
		 i++)  {
		
        sb = i < input.length - 1 ? sb.append(input[i]).append(delimiter) : sb.append(input[i]);
			
    
		}
    return sb.toString();
		

	}


}