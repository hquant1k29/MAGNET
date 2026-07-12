public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < input.length;
		 i++)  {
		
        sb.append(input[i]);
			
        sb.append(delimiter);
			
    
		}
    if(sb.length() > 0)
        return sb.substring(0, sb.length()-delimiter.length());
		
    return "";
		

	}


}