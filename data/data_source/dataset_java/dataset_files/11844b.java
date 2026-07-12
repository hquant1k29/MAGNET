public class GPTCloneBench  {

 private String join (String [] input, String delimiter)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int i;
		
    for (i = 0;
		 i < input.length - 1;
		 i++)  {
		
        sb.append (input[i] + delimiter);
			
    
		}
    sb.append(input[i]);
		
    return sb.toString ();
		

	}


}